package PizzaDecorator;

public class OnionDecorator extends PizzaDecorator{
    public OnionDecorator(Pizza pizza){
        super(pizza);
    }

    @Override 
    public String getDesc(){
        return super.getDesc() + " + Onion";
    }

    @Override 
    public double getCost(){
        return super.getCost() + 20.0;
    }
}
