package abstractfactory;

public class AndroidCamera implements Camera {
    public void takePhoto() {
        System.out.println("Android camera: 50MP ultra-wide photo taken");
    }
}
