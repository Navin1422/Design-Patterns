package Singleton;
import Singleton.AppConfig;

public class AppConfig {
    private static AppConfig instance = null;

    private AppConfig(){
        System.out.println("AppConfig Objects Created");
    }

    public static AppConfig getInstance(){
        if(instance == null){
            instance = new AppConfig();
        }

        return instance;
    }

    public void showConfig(){
        System.out.println("Application: Online Shopping");
    }
}
