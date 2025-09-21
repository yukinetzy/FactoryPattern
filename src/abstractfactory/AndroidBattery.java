package abstractfactory;

public class AndroidBattery implements Battery {
    public void showCapacity() {
        System.out.println("Battery: 5000mAh (Android)");
    }
}
