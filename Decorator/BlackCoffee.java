package Decorator;

public class BlackCoffee implements Coffee{
    
    @Override 
    public String getDesc(){
        return "Black Coffee";
    }

    @Override 
    public double getCost(){
        return 100.0;
    }
}
