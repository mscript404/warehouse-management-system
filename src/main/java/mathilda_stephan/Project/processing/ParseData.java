package mathilda_stephan.Project.processing;

import mathilda_stephan.Project.domain.*;

public class ParseData {

    public static Warehouse parseWarehouse(String line){
        Warehouse wh;
        String[] parts=line.split(",");
        String id= parts[0].trim();
        String location=parts[1].trim();
        wh=new Warehouse(id, location);
        return wh;
    }

    public static InventoryWrap parseInventory(String line){
        InventoryWrap inv;
        String[] parts= line.split(",");
        String warehouseId=parts[0].trim();
        String productName=parts[1].trim();
        String measurement=parts[2].trim();
        inv=new InventoryWrap(warehouseId, new Product(productName, measurement));
        return inv;
    }
}
