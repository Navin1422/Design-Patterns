package Decorator;

public class MilkDecorator extends CoffeeDecorator{
    public MilkDecorator(Coffee coffee){
        super(coffee);
    }

    @Override 
    public String getDesc(){
        return super.getDesc() + " + Milk";
    }

    @Override 
    public double getCost(){
        return super.getCost() + 20.0;
    }
}
