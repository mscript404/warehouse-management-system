package mathilda_stephan.Project.processing;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import mathilda_stephan.Project.domain.*;

public class WarehouseManager {
    private Map<String, Warehouse> warehouses= new LinkedHashMap<>();

    public void loadWarehouses(List<String> lines){
        for(String line: lines){
            if(line.isEmpty()) 
                continue;
            Warehouse wh= ParseData.parseWarehouse(line);
            warehouses.put(wh.getID().toUpperCase(), wh);
        }
    }

    public void loadInventory(List<String> lines){
        for(String line: lines){
            if(line.isEmpty()) 
                continue;
            InventoryWrap inv= ParseData.parseInventory(line);
            Warehouse wh= warehouses.get(inv.getWarehouseId());
            if(wh==null)
                continue;
            wh.addProductToInventory(inv.getProduct());
        }
    }

    public int createWarehouse(String[] parts) {
    String id       = parts[1].trim().toUpperCase();
    String location = parts[2].trim();

    if (warehouses.containsKey(id)) {
        return -1;
    }

    if (locationExists(location)) {
        return -2;
    }

    Warehouse wh = new Warehouse(id, location);
    warehouses.put(id, wh);
    addProductsLine(wh, parts, 3);
    return 0;
    }

    private boolean locationExists(String location) {
        for (Warehouse wh : warehouses.values()) {
            if (wh.getLocation().equalsIgnoreCase(location)) return true;
        }
        return false;
    }

    public Warehouse findByLocation(String location){
        for(Warehouse wh: warehouses.values()){
            if(wh.getLocation().equalsIgnoreCase(location)) 
                return wh;
        }
        return null;
    }

    public boolean addProducts(String[] parts){
        String location=parts[1].trim();
        Warehouse wh= findByLocation(location);
        if(wh==null){
            return false;
        }
        addProductsLine(wh, parts, 2);
        return true;
    }

    public Map<String, Warehouse> getWarehouses(){
        return warehouses;
    }

    private void addProductsLine(Warehouse wh, String[] parts, int startIndex){
        for(int i=startIndex; i+1<parts.length; i+=2){
            String name=parts[i].trim();
            String measurement=parts[i+1].trim();
            Product product= new Product(name, measurement);
            wh.addProductToInventory(product);
        }
    }
}
