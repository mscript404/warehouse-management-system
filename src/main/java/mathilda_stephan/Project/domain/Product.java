package mathilda_stephan.Project.domain;

public class Product implements Comparable<Product>{
    private static int counterID=100;
    private final int id;
    private String name;
    private Measurement weight;

    public Product(String name, double weightValue, String weightUnit){
        this.id=counterID++;
        this.name=name;
        this.weight=new Measurement(weightValue, weightUnit);
    }

    public Product(String name, String measurement){
        this.id=counterID++;
        this.name=name;
        this.weight=new Measurement(measurement);
    }

    @Override
    public String toString(){
        return "Product Id: "+id+", Name: "+name+", Weight: "+weight.toString();
    }

    @Override
    public int compareTo(Product other){

        int weightCompare= this.weight.compareTo(other.weight);

        if(weightCompare!=0){
            return weightCompare;
        } // returns -1 or 1

        return this.name.compareToIgnoreCase(other.name); //if true 0 if not -1 or 1
    }

    public boolean hasSameName(Product other){
        return this.name.equalsIgnoreCase(other.name);
    }

    public boolean hasSameWeight(double requestedQuantity){
        return weight.isGreaterOrEqual(requestedQuantity);
    }

    public double getWeightAsDouble(){
        double w;
        String weightString= weight.toString();
        String[] parts= weightString.split(" ");
        w = Double.parseDouble(parts[0]);
        return w;
    }

    public void updateWeight(Product other){
        this.weight.addMeasurement(other.weight);
    }

    public Product copyOf(double quantity){
        return new Product(name, quantity, weight.getUnit());
    }

    public void reduceWeight(double quantity){
        weight.subtract(quantity);
    }

    public String toInventoryLine(){
        return name + ","+weight.toString();
    }
    
}

