package abstractfactory;

public class IOSCamera implements Camera {
    public void takePhoto() {
        System.out.println("iOS camera: 48MP ProRAW photo taken");
    }
}
