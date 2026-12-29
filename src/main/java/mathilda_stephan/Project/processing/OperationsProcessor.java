package mathilda_stephan.Project.processing;

import java.util.List;

public class OperationsProcessor {

    private final WarehouseManager manager;
    private final Shipping shipping;

    public OperationsProcessor(WarehouseManager manager, Shipping shipping) {
        this.manager= manager;
        this.shipping= shipping;
    }

    public void process(List<String> lines) {
        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty())
                continue;

            String[] parts=line.split(",");
            String cmd=parts[0].trim();
            switch (cmd) {
                case "Create Warehouse"-> {
                    int result = manager.createWarehouse(parts);
                    switch (result) {
                        case -1-> System.out.println("  [!] This warehouse ID already exists: "+parts[1].trim());
                        case -2-> System.out.println("  [!] This location already exists: " +parts[2].trim());
                    }}

                case "Add Product"-> {
                    boolean success = manager.addProducts(parts); //l add product bt red true eza le2it wh
                    if (!success) 
                    System.out.println("  [!] Warehouse not found: "+parts[1].trim());
                }
                case "Ship"-> shipping.process(parts);
                default-> System.out.println("  [!] Unknown command: "+cmd);
            }
        }
    }
}