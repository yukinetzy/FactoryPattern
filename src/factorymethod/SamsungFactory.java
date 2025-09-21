package factorymethod;

public class SamsungFactory implements PhoneFactory {
    public Phone createPhone() {
        return new Samsung();
    }
}
