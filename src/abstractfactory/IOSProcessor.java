package abstractfactory;

public class IOSProcessor implements Processor {
    public void runApp(String appName) {
        System.out.println("Running " + appName + " on A16 Bionic CPU");
    }
}
