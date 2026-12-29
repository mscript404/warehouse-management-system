package mathilda_stephan.Project.processing;

import mathilda_stephan.Project.domain.Product;

public class InventoryWrap {
    private final String warehouseId;
    private final Product product;

    public InventoryWrap(String whId, Product product){
        this.warehouseId=whId;
        this.product=product;
    }
    public String getWarehouseId() {
        return warehouseId;
    }
    public Product getProduct() {
        return product;
    }
}
