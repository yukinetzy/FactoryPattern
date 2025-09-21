package factorymethod;

public class FactoryMethod {
    public static void main(String[] args) {
        PhoneFactory factory;

        factory = new iPhoneFactory();
        factory.createPhone().getSpecifications();

        factory = new SamsungFactory();
        factory.createPhone().getSpecifications();

        factory = new XiaomiFactory();
        factory.createPhone().getSpecifications();
    }
}
