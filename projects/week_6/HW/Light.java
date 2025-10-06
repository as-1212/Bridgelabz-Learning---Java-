class Light {
    String type;
    int watt;

    Light() {
        this("Generic", 0);
        System.out.println("Light default constructor");
    }

    Light(String type) {
        this(type, 60);
        System.out.println("Light single-arg constructor");
    }

    Light(String type, int watt) {
        this.type = type;
        this.watt = watt;
        System.out.println("Light two-arg constructor: " + type + ", " + watt + "W");
    }
}

class LED extends Light {
    String color;

    LED() {
        this("LED", 10, "White");
        System.out.println("LED default constructor");
    }

    LED(String type, int watt, String color) {
        super(type, watt);
        this.color = color;
        System.out.println("LED constructor: " + color);
    }

    public static void main(String[] args) {
        LED led = new LED();
    }
}
