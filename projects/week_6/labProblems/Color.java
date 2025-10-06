class Color {
    String name;
    Color(String name) {
        this.name = name;
        System.out.println("Color: " + name);
    }
}

class PrimaryColor extends Color {
    int intensity;
    PrimaryColor(String name, int intensity) {
        super(name);
        this.intensity = intensity;
        System.out.println("Primary Color Intensity: " + intensity);
    }
}

class RedColor extends PrimaryColor {
    String shade;
    RedColor(String name, int intensity, String shade) {
        super(name, intensity);
        this.shade = shade;
        System.out.println("Red Color Shade: " + shade);
    }

    public static void main(String[] args) {
        RedColor red = new RedColor("Red", 90, "Dark Red");
    }
}
