package Singleton;
//import Singleton.AppConfig;

public class Main{
    public static void main(String[] args) {
        AppConfig config1 = AppConfig.getInstance();
        AppConfig config2 = AppConfig.getInstance();

        config1.showConfig();
        System.out.println("Are both objects same? " 
            + (config1 == config2)
        );
    }
}