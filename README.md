# Warehouse Management System

A Java console application that manages warehouses and their inventory, ships products between locations and reports the results.

Built by **Mathilda Stephan** at Antonine University.

## Features

- Load warehouses and inventory from text files or from the console
- Create warehouses and add products, merging products that share a name
- Ship products between locations, tracking successful, partial and failed shipments
- Run a batch of commands from an operations file
- Write reports to the console, to files, or both
- Handle missing, unreadable and wrongly encoded files

## Structure

| Package | Role |
| --- | --- |
| `Application` | Menu and program entry point |
| `domain` | Warehouses, products and measurements |
| `processing` | Parsing, operations, shipping and reports |
| `IO` | Console and file readers and writers behind two interfaces |

## Run

Requires Java 17 or later. Open the project in IntelliJ or VS Code and run `Main`, or from the project folder:

```
mvn compile
java -cp target/classes mathilda_stephan.Project.Application.Main
```

When asked, enter `Warehouses.txt`, `Inventory.txt` and `Operations.txt`.

## Input format

| File | Line format |
| --- | --- |
| Warehouses | `ID,Location` |
| Inventory | `WarehouseID,Product,Quantity Unit` |

Operations file:

```
Create Warehouse,W4,Baalbek,Apple,25 kg,Orange,20 kg
Add Product,Beirut,Mango,5 kg
Ship,Zahle,Beirut,Apple,8 kg
```
