package abstractfactory;

public class AndroidProcessor implements Processor {
    public void runApp(String appName) {
        System.out.println("Running " + appName + " on Snapdragon CPU");
    }
}
