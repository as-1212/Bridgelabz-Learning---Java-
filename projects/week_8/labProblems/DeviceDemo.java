abstract class Device {
    protected String brand;
    protected String model;

    public Device(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public abstract void powerOn();
}

interface Connectable {
    void connect();
}

class Smartphone extends Device implements Connectable {
    public Smartphone(String brand, String model) {
        super(brand, model);
    }

    @Override
    public void powerOn() {
        System.out.println("Smartphone " + brand + " " + model + " is now ON.");
    }

    @Override
    public void connect() {
        System.out.println("Smartphone connected to Wi-Fi and Mobile Network.");
    }
}

public class DeviceDemo {
    public static void main(String[] args) {
        Smartphone s = new Smartphone("Samsung", "Galaxy S25");
        s.powerOn();
        s.connect();
    }
}
