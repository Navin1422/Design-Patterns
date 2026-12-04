package PizzaDecorator;

public class Main {
    public static void main(String... args){
        Pizza pizza1 = new BasePizza();
        Pizza pizza2 = new PaneerDecorator(pizza1);
        Pizza pizza3 = new CapcicumDecorator(pizza2);
        Pizza pizza4 = new OnionDecorator(pizza3);
        Pizza pizza5 = new OnionDecorator(pizza2);

        printPizza(pizza1);
        printPizza(pizza2);
        printPizza(pizza3);
        printPizza(pizza4);
        printPizza(pizza5);
    }

    private static void printPizza(Pizza pizza){
        System.out.println(pizza.getDesc());
        System.out.println("Cost Rs. " + pizza.getCost());
        System.out.println("--------------------");
    }
}
