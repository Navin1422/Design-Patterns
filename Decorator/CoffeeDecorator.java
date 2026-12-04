package Decorator;

public abstract class CoffeeDecorator implements Coffee{
    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee){
        this.coffee = coffee;
    }

    @Override 
    public String getDesc(){
        return coffee.getDesc();
    }

    @Override 
    public double getCost(){
        return coffee.getCost();
    }
}
