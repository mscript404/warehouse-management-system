package mathilda_stephan.Project.domain;
import java.util.ArrayList;

public class ProductList extends ArrayList<Product> {

    public ProductList(){
        super();
    }

    @Override
    public boolean add(Product newProduct){

        for(Product p: this){
            if(p.hasSameName(newProduct)){
                p.updateWeight(newProduct);
                return true;
            }
        }
        return super.add(newProduct);
    }

}
