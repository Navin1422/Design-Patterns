package Decorator;

public class ChocolateDecorator extends CoffeeDecorator{
    public ChocolateDecorator(Coffee coffee){
        super(coffee);
    }

    @Override 
    public String getDesc(){
        return super.getDesc() + " + Chocolate";
    }

    @Override 
    public double getCost(){
        return super.getCost() + 30.0;
    }
}
