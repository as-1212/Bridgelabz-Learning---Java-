class Phone {
    String brand;
    String model;

    Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
        System.out.println("Phone constructor: " + brand + " " + model);
    }
}

class SmartPhone extends Phone {
    String operatingSystem;

    SmartPhone(String brand, String model, String operatingSystem) {
        super(brand, model);
        this.operatingSystem = operatingSystem;
        System.out.println("SmartPhone constructor: " + operatingSystem);
    }

    public static void main(String[] args) {
        SmartPhone sp = new SmartPhone("Apple", "iPhone 14", "iOS");
    }
}
