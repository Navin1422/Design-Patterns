package PizzaDecorator;

public class BasePizza implements Pizza{

    @Override 
    public String getDesc(){
        return "Base Pizza";
    }

    @Override 
    public double getCost(){
        return 120.0;
    }
    
}
