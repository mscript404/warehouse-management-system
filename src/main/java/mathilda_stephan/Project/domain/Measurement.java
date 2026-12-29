package mathilda_stephan.Project.domain;
import java.util.Objects;

public class Measurement implements Comparable<Measurement>, Adjustable{
    private double quantity;
    private String unit;

    public Measurement(double quantity, String unit){
        if(quantity<0){
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity=quantity;
        this.unit=unit;
    }

    public Measurement(String measurement){
        String[] parts= measurement.split(" ");
        double numeric=Double.parseDouble(parts[0]);
        if(numeric<0){
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        this.quantity=numeric;
        this.unit=parts[1];
    }

    public void addMeasurement(Measurement other){
        if(other!=null){
            this.quantity += other.quantity;
        }
    }

    public void subtract(double value){
        this.quantity -= value;
    }

    public String getUnit(){
        return unit;
    }

    @Override
    public String toString(){
        return quantity +" "+ unit;
    }

    @Override
    public boolean equals(Object obj){
        if(this==obj) return true;
        if((obj==null) || (this.getClass()!=obj.getClass())) return false;

        Measurement other=(Measurement) obj;

        long thisRounded=Math.round(this.quantity*100);
        long otherRounded=Math.round(other.quantity*100);

        return thisRounded==otherRounded && this.unit.equalsIgnoreCase(other.unit);
    }

    @Override
    public int hashCode(){
        return Objects.hash(Math.round(quantity*100), unit.toLowerCase());
    }

    @Override
    public int compareTo(Measurement other){
        return Double.compare(this.quantity, other.quantity);
    }

    @Override
    public double adjust(double factor){
        this.quantity *= factor;
        
        if(this.quantity<0){
            this.quantity=0;
        }
        return this.quantity;
    }

    public boolean isGreaterOrEqual(double value){
        return this.quantity>=value;
    }

}

