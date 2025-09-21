package factorymethod;

public class iPhoneFactory implements PhoneFactory {
    public Phone createPhone() {
        return new iPhone();
    }
}
