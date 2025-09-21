package abstractfactory;

public class IOSBattery implements Battery {
    public void showCapacity() {
        System.out.println("Battery: 4350mAh (iOS)");
    }
}
