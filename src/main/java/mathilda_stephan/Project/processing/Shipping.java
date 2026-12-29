package mathilda_stephan.Project.processing;

import java.util.ArrayList;
import java.util.List;

import mathilda_stephan.Project.domain.*;

public class Shipping {
    private final WarehouseManager manager;
    private final List<ShippingHistory> history= new ArrayList<>();

    private int successCount=0;
    private int partialCount=0;
    private int failedCount=0;

    public Shipping(WarehouseManager manager){
        this.manager=manager;
    }

    public void process(String[] parts){
        String src= parts[1].trim();
        String dest=parts[2].trim();
        String productName=parts[3].trim();
        String quantity= parts[4].trim();

        String[] qttParts= quantity.split(" ");
        double requestedQuantity= Double.parseDouble(qttParts[0]);
        String unit= qttParts[1];

        Warehouse source= manager.findByLocation(src);
        Warehouse destination=manager.findByLocation(dest);

        if(source==null || destination==null){
            history.add(new ShippingHistory(src, dest, productName, requestedQuantity, 0, unit, false));
            failedCount++;
            return;
        }

        Product found= source.findInInventory(productName);

        if(found==null){
            history.add(new ShippingHistory(src, dest, productName, requestedQuantity, 0, unit, false));
            failedCount++;
            return;
        }

        double availableQuantity= found.getWeightAsDouble();

        destination.addProductToInventory(source.shipProduct(productName, requestedQuantity));

        ShippingHistory entry= new ShippingHistory(src, dest, productName, requestedQuantity, availableQuantity, unit, true);
        history.add(entry);

        if(entry.getStatus()==ShippingHistory.SUCCESS){
            successCount++;
        }
        else{
            partialCount++;
        }
    }

        public List<ShippingHistory> getHistory() {
            return history;
        }

        public int getSuccessCount() {
            return successCount;
        }

        public int getPartialCount() {
            return partialCount;
        }

        public int getFailedCount() {
            return failedCount;
    }
}
