package Decorator;

public class SugarDecorator extends CoffeeDecorator{
    public SugarDecorator(Coffee coffee){
        super(coffee);
    }

    @Override 
    public String getDesc(){
        return super.getDesc() + " + Sugar";
    }

    @Override 
    public double getCost(){
        return super.getCost() + 10.0;
    }
}
