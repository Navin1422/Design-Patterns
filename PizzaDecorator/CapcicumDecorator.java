package PizzaDecorator;

public class CapcicumDecorator extends PizzaDecorator {
    public CapcicumDecorator(Pizza pizza){
        super(pizza);
    }

    @Override 
    public String getDesc(){
        return super.getDesc() + " + Capcicum";
    }

    @Override 
    public double getCost(){
        return super.getCost() + 30.0;
    }
}
