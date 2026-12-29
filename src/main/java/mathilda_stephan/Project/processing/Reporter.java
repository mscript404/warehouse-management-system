package mathilda_stephan.Project.processing;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import mathilda_stephan.Project.IO.OutputWriter;
import mathilda_stephan.Project.domain.*;


public class Reporter {
    private final Shipping shipping;
    private final WarehouseManager manager;
    private final OutputWriter writer;

    public Reporter(Shipping shipping, WarehouseManager manager, OutputWriter writer){
        this.shipping=shipping;
        this.manager=manager;
        this.writer=writer;
    }

    public void writeReport() throws IOException{
        List<String> lines= new ArrayList<>();

        lines.add("Successful Shipments: "+shipping.getSuccessCount());
        lines.add("Partial Shipments: "+shipping.getPartialCount());
        lines.add("Failed Shipments: "+shipping.getFailedCount());
        lines.add("");
        lines.add("Shipment History:");

        lines.add("Successful: ");

        for(ShippingHistory  h: shipping.getHistory()){
            if(h.getStatus()== ShippingHistory.SUCCESS){
                lines.add("     -Ship "+h.getRequestedQuantity()
                    +" "+h.getUnit()+ " of " + h.getProductName()
                    + " from " + h.getSource()
                    + " to " + h.getDestination());
            }
        }

        lines.add("Partial:");
        for(ShippingHistory h:  shipping.getHistory()){
            if(h.getStatus()==ShippingHistory.PARTIAL){
                lines.add("     -Ship "+h.getRequestedQuantity()
                    +" "+h.getUnit()+ " of " + h.getProductName()
                    + " from " + h.getSource()
                    + " to " + h.getDestination()
                    +" (only "+h.getAvailableQuantity()+ " " +h.getUnit() + " available)");
            }
        }

        lines.add("Failed: ");
        for(ShippingHistory h:  shipping.getHistory()){
            if(h.getStatus()==ShippingHistory.FAILED){
                lines.add("     -Ship "+h.getRequestedQuantity()
                    +" "+h.getUnit()+ " of " + h.getProductName()
                    + " from " + h.getSource()
                    + " to " + h.getDestination());
            }
        }

        writer.writeLines(lines);
    }

    public void writeWarehouses() throws IOException{
        List<String> lines= new ArrayList<>();

        for(Map.Entry<String, Warehouse> entry: manager.getWarehouses().entrySet()){
            Warehouse wh= entry.getValue();
            lines.add(wh.getID() + ","+ wh.getLocation());
        }

        writer.writeLines(lines);
    }

    public void writeInventory() throws IOException{
        List<String> lines= new ArrayList<>();

        for(Map.Entry<String, Warehouse> entry: manager.getWarehouses().entrySet()){
            Warehouse wh= entry.getValue();
            wh.sortInventory();
            for(Product p: wh.getInventory()){
                lines.add(wh.getID()+","+p.toInventoryLine());
            }
        }

        writer.writeLines(lines);
    }

}
