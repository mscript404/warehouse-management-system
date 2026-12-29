package mathilda_stephan.Project.domain;
import java.util.Collections;

public class Warehouse {
    private final String id;
    private String location;
    private ProductList inventory;
    private ProductList shipment;

    public Warehouse(String id, String location){
        this.id=id;
        this.location=location;
        this.inventory= new ProductList();
        this.shipment= new ProductList();
    }

    public String getID(){
        return id;
    }

    public String getLocation(){
        return location;
    }

    public Product findInInventory(String productName) {
        for (Product p : inventory) {
            if (p.hasSameName(new Product(productName, 0, ""))) {
                return p;
            }
        }
        return null;
        }

    public Product shipProduct(String productName, double requestedQuantity){
        Product found= findInInventory(productName);
        double moved= Math.min(requestedQuantity, found.getWeightAsDouble());

        shipment.add(found.copyOf(moved));
        Product toShip= found.copyOf(moved);
        found.reduceWeight(moved);

        if(found.getWeightAsDouble()<=0){
            inventory.remove(found);
        }
        return toShip;
    }

        public void sortInventory(){
            Collections.sort(inventory);
        }

/*       public void displayShipped(){
            for(Product p: shipment){
                System.out.println(p.toString());
            }
        }
*/ //quiz requirement, didn't use

        public void addProductToInventory(Product p){
            inventory.add(p);
        }

        public ProductList getShipment(){
            return shipment;
        }
        public ProductList getInventory(){
            return inventory;
        }

    }
