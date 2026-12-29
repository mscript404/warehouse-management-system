package mathilda_stephan.Project.processing;

public class ShippingHistory {
    
    public static final int SUCCESS=0;
    public static final int PARTIAL=1;
    public static final int FAILED=2;

    private final String source;
    private final String destination;
    private final String productName;
    private final double requestedQuantity;
    private final double availableQuantity;
    private final int status;
    private final String unit;

    public ShippingHistory(String source, String destination, String productName, double requestedQuantity, double availableQuantity, String unit, boolean exists){
        this.source=source;
        this.destination=destination;
        this.productName=productName;
        this.requestedQuantity=requestedQuantity;
        this.availableQuantity=availableQuantity;
        this.unit=unit;
        
        if(!exists){
            this.status=FAILED;
        }
        else if(availableQuantity>=requestedQuantity){
            this.status=SUCCESS;
        }
        else{
            this.status=PARTIAL;
        }
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getProductName() {
        return productName;
    }

    public double getRequestedQuantity() {
        return requestedQuantity;
    }

    public double getAvailableQuantity() {
        return availableQuantity;
    }

    public int getStatus() {
        return status;
    }

    public String getUnit() {
        return unit;
    }
}
