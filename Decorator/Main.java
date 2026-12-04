package Decorator;

public class Main {
    public static void main(String... args){
        Coffee coffee1 = new BlackCoffee();
        Coffee coffee2 = new MilkDecorator(coffee1);
        Coffee coffee3 = new SugarDecorator(coffee2);
        Coffee coffee4 = new ChocolateDecorator(coffee3);
        Coffee coffee5 = new ChocolateDecorator(coffee1);

        printCoffee(coffee1);
        printCoffee(coffee2);
        printCoffee(coffee3);
        printCoffee(coffee4);
        printCoffee(coffee5);
    }

    private static void printCoffee(Coffee coffee){
        System.out.println(coffee.getDesc());
        System.out.println(coffee.getCost());
        System.out.println("------------------------");
    }
}
