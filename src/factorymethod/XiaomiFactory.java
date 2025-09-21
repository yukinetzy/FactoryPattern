package factorymethod;

public class XiaomiFactory implements PhoneFactory {
    public Phone createPhone() {
        return new Xiaomi();
    }
}
