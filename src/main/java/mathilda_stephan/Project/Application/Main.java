package mathilda_stephan.Project.Application;

import java.io.IOException;
import java.nio.charset.MalformedInputException;
import java.nio.file.AccessDeniedException;
import java.nio.file.NoSuchFileException;
import java.util.Scanner;

import mathilda_stephan.Project.IO.*;
import mathilda_stephan.Project.processing.*;

import java.util.List;

public class Main{
    private static final Scanner scanner= new Scanner(System.in);
    private static final WarehouseManager manager= new WarehouseManager();
    private static final Shipping shipping= new Shipping(manager);
    private static final OperationsProcessor processor= new OperationsProcessor(manager, shipping);
    private static final InputReader consoleReader=new ConsoleReader();
    private static final OutputWriter consoleWriter=new ConsoleWriter();

    public static void main(String[] args){

        System.out.println("--------------------------------------------------");
        System.out.println(" WAREHOUSE MANAGEMENT SYSTEM ");
        System.out.println("--------------------------------------------------");

        System.out.println(" How would you like to load initial data?");
        System.out.println(" 1. From files.");
        System.out.println(" 2. From console input. ");
        System.out.print(" Please enter your choice: ");
        String choice= scanner.nextLine().trim();
        switch(choice){
            case "1"->loadFromfiles();
            case "2"->loadFromConsole();
            default->{
                System.out.println(" [!] Invalid choice, defaulting to file input.");
                loadFromfiles();
            }
        }

        loadOperationsFile();

        boolean running=true;
        while(running){
            System.out.println();
            System.out.println("--------------------------------------------------");
            System.out.println("                 MAIN MENU");
            System.out.println("--------------------------------------------------");
            System.out.println(" 1. Create a new warehouse");
            System.out.println(" 2. Add products to a warehouse");
            System.out.println(" 3. Ship a product");
            System.out.println(" 4. Generate report");
            System.out.println(" 5. Execute operations file");
            System.out.println(" 6. Exit");
            System.out.println("--------------------------------------------------");
            System.out.print("Please enter your choice: ");

            String choice2=scanner.nextLine().trim();
            switch(choice2){
                case "1"->handleCreateWarehouse();
                case "2"->handleAddProducts();
                case "3"->handleShipment();
                case "4"->handleGenerateReport();
                case "5"->loadOperationsFile();
                case "6"-> running=false;
                default-> System.out.println(" [!] Invalid choice, please try again.");
            }
        }

        System.out.println("--------------------------------------------------");
        System.out.println("Thank you for using the warehouse management system!");
        System.out.println("--------------------------------------------------");
        scanner.close();
}

    private static void loadFromfiles(){
        while(true){
        System.out.print(" Enter warehouses file path (eg. warehouses.txt): ");
        String warehousesPath=scanner.nextLine().trim();
        try{
            InputReader reader= new FileReader(warehousesPath);
            manager.loadWarehouses(reader.readLines());
            System.out.println(" [>] Warehouses loaded successfully."); //eza zbtt
            break;
        }catch(IOException e){
            printIOError(e, warehousesPath);

            System.out.print(" Retry?(yes/no): ");
            String retry= scanner.nextLine().trim();
            if(!retry.equalsIgnoreCase("yes")){
                System.out.println(" [!] Skipping warehouse loading.");
                break;
            }
        }
        }

        while(true){
        System.out.print(" Enter inventory file path (eg. inventory.txt): ");
        String inventoryPath=scanner.nextLine().trim();
        try{
            InputReader reader=new FileReader(inventoryPath);
            manager.loadInventory(reader.readLines());
            System.out.println(" [>] Inventory loaded successfully."); //eza zbtt
            break;
        }catch(IOException e){
            printIOError(e, inventoryPath);

            System.out.print(" Retry?(yes/no): ");
            String retry= scanner.nextLine().trim();
            if(!retry.equalsIgnoreCase("yes")){
                System.out.println(" [!] Skipping inventory loading.");
                break;
            }
        }
        }
    }

    private static void loadFromConsole(){
        //warehouses
        System.out.println();
        System.out.println("Please enter warehouse lines one by one.");
        System.out.println("eg: w1,zahle");

        try{
            manager.loadWarehouses(consoleReader.readLines());
            System.out.println(" [>] Warehouses loaded.");
        } catch(IOException e){
            System.out.println(" [!] Error reading warehouses: "+e.getMessage());
        }

        //Inventory
        System.out.println();
        System.out.println("Please enter inventory lines one by one.");
        System.out.println("eg: w1,apple,10 kg");

        try{
            manager.loadInventory(consoleReader.readLines());
            System.out.println(" [>] Inventory loaded.");
        } catch(IOException e){
            System.out.println(" [!] Error reading inventory: "+e.getMessage());
        }
    }

    private static void loadOperationsFile(){
        System.out.println();
        System.out.print(" Load operations file?(yes/no): ");
        String answer= scanner.nextLine().trim();
        if(!answer.equalsIgnoreCase("yes"))
            return;
        while(true){
            System.out.print(" Enter operations file path (eg. operations.txt): ");
            String operationsPath=scanner.nextLine().trim();

        try{
            InputReader reader= new FileReader(operationsPath);
            List<String> lines=reader.readLines();
            processor.process(lines);
            System.out.println(" [>] Operations processed successfully.");
            break;
        }catch(IOException e){
            printIOError(e, operationsPath);

            System.out.print(" Retry?(yes/no): ");
            String retry= scanner.nextLine().trim();
            if(!retry.equalsIgnoreCase("yes")){
                System.out.println(" [!] Skipping operations loading.");
                break;
            }
        }
        }
    }

    //The menu methods
    private static void handleCreateWarehouse() {
    System.out.println();
    System.out.println("  [CREATE WAREHOUSE]");
    System.out.println("  Format: ID,Location,ProductName,Quantity Unit,...");
    System.out.println("  Example: W4,Baalbek,Apple,25 kg,Orange,20 kg");
    System.out.println();

    try {
        List<String> lines= consoleReader.readLines();
        for (String line : lines) {
            line= line.trim();
            if (line.isEmpty())
                continue;

            String[] parts= ("Create Warehouse,"+line).split(",");

            if (parts.length< 3) {
                System.out.println("  [!] Invalid format,skipping: "+line);
                continue;
            }

            int productPartsCount= parts.length-3;
            if (productPartsCount% 2 !=0) {
                System.out.println("  [!] Invalid product format,skipping: "+line);
                continue;
            }

            int result= manager.createWarehouse(parts);
            System.out.println();
            switch (result) {
                case -1->{ System.out.println("  [!] ID already exists: "+parts[1].trim());}
                case -2->{ System.out.println("  [!] Location already exists: "+parts[2].trim()); }
                case 0->{ System.out.println("  [>] Warehouse created successfully.");}
            }
        }
    } catch (IOException e) {
        System.out.println("  [!] Error reading input: " +e.getMessage());
    }
}

private static void handleAddProducts() {
    System.out.println();
    System.out.println("  [ADD PRODUCTS]");
    System.out.println("  Format: Location,ProductName,Quantity Unit,...");
    System.out.println("  Example: Beirut,Mango,5 kg,Strawberry,30 box");
    System.out.println();

    try {
        List<String> lines= consoleReader.readLines();
        for (String line : lines) {
            line= line.trim();
            if (line.isEmpty())
                continue;

            String[] parts= ("Add Product," + line).split(",");

            if (parts.length< 4) {
                System.out.println("  [!] Invalid format,skipping: "+line);
                continue;
            }

            int productPartsCount= parts.length- 2;
            if (productPartsCount % 2 != 0) {
                System.out.println("  [!] Invalid product format,skipping: "+line);
                continue;
            }

            boolean result= manager.addProducts(parts);
            System.out.println();
            if(!result) {
                System.out.println("  [!] Warehouse not found: "+parts[1].trim());
            } else {
                System.out.println("  [>] Products added to: "+parts[1].trim());
            }
        }
    } catch(IOException e) {
        System.out.println("  [!] Error reading input: " +e.getMessage());
    }
}

private static void handleShipment() {
    System.out.println();
    System.out.println("  [SHIP PRODUCT]");
    System.out.println("  Format: Source,Destination,ProductName,Quantity Unit");
    System.out.println("  Example: Zahle,Beirut,Apple,8 kg");
    System.out.println();

    try {
        List<String> lines= consoleReader.readLines();

        for (String line : lines) {
            line= line.trim();
            if (line.isEmpty()) continue;

            String[] parts= ("Ship," +line).split(",");

            if (parts.length != 5) {
                System.out.println("  [!] Invalid format,skipping: "+line);
                continue;
            }

            String[] mParts= parts[4].trim().split(" ");
            if (mParts.length != 2) {
                System.out.println("  [!] Invalid measurement,skipping: "+line);
                continue;
            }

            try {
                Double.parseDouble(mParts[0]);
            } catch (NumberFormatException e) {
                System.out.println("  [!] Invalid quantity,skipping: "+line);
                continue;
            }

            shipping.process(parts);
            System.out.println();
            System.out.println("  [>] Shipment processed: " +line);
        }
    } catch(IOException e) {
        System.out.println("  [!] Error reading input: " +e.getMessage());
    }
}

private static void handleGenerateReport() {
        System.out.println();
        System.out.println("  GENERATE REPORT");
        System.out.println("  Where would you like the report?");
        System.out.println("  1. Console");
        System.out.println("  2. Files");
        System.out.println("  3. Both");
        System.out.print("Please enter your choice: ");

        String choice= scanner.nextLine().trim();
        switch (choice) {
            case "1"-> writeReportToConsole();
            case "2"-> writeReportToFiles();
            case "3"->{ 
                writeReportToConsole(); 
                writeReportToFiles();}
            default-> System.out.println("  [!] Invalid choice.");
        }
    }

    private static void writeReportToConsole() {
        try {
            Reporter reporter = new Reporter(shipping, manager, consoleWriter);

            System.out.println();
            System.out.println("--------------------------------------------------");
            System.out.println("SHIPMENT REPORT");
            System.out.println("--------------------------------------------------");
            reporter.writeReport();

            System.out.println();
            System.out.println("--------------------------------------------------");
            System.out.println("WAREHOUSES OUTPUT");
            System.out.println("--------------------------------------------------");
            reporter.writeWarehouses();

            System.out.println();
            System.out.println("--------------------------------------------------");
            System.out.println("INVENTORY OUTPUT");
            System.out.println("--------------------------------------------------");
            reporter.writeInventory();
        } catch(IOException e) {
            System.out.println("  [!] Error writing to console: " +e.getMessage());
        }
    }

    private static void writeReportToFiles() {
        System.out.print("\n  Enter report file path (eg. Report.txt): ");
        String reportPath= scanner.nextLine().trim();

        System.out.print("  Enter warehouses output path (eg. Warehouses_out.txt): ");
        String warehousesPath= scanner.nextLine().trim();

        System.out.print("  Enter inventory output path (eg. Inventory_out.txt): ");
        String inventoryPath= scanner.nextLine().trim();

        try{
            new Reporter(shipping, manager, new FileWriter(reportPath)).writeReport();
            System.out.println("  [>] Report written to " +reportPath);
        }catch (IOException e) { printIOError(e, reportPath);}

        try{
            new Reporter(shipping, manager, new FileWriter(warehousesPath)).writeWarehouses();
            System.out.println("  [>] Warehouses written to " +warehousesPath);
        }catch (IOException e) { printIOError(e, warehousesPath);}

        try{
            new Reporter(shipping, manager, new FileWriter(inventoryPath)).writeInventory();
            System.out.println("  [>] Inventory written to " +inventoryPath);
        }catch (IOException e) { printIOError(e, inventoryPath);}
    }

    private static void printIOError(IOException e, String path){
        if(e instanceof NoSuchFileException){
            System.out.println(" [!] File not found: "+path);
        }else if(e instanceof AccessDeniedException){
            System.out.println(" [!] Access was denied: "+path);
        }else if(e instanceof MalformedInputException){
            System.out.println(" [!] Make sure file is UTF-8 encoded: "+path);
        }else{
            System.out.println(" [!] Unexpected error "+e.getMessage());
        }
    }
}