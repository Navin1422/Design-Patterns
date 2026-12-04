package PizzaDecorator;

public class PaneerDecorator extends PizzaDecorator{
    public PaneerDecorator(Pizza pizza){
        super(pizza);
    }

    @Override 
    public String getDesc(){
        return super.getDesc() + " + Paneer";
    }

    @Override 
    public double getCost(){
        return super.getCost() + 40.0;
    }
}
