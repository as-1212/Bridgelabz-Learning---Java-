class Instrument {
    String name;
    String material;

    Instrument(String name, String material) {
        this.name = name;
        this.material = material;
    }

    void play() {
        System.out.println("Playing instrument: " + name);
    }
}

class Piano extends Instrument {
    int keys;
    Piano(String name, String material, int keys) {
        super(name, material);
        this.keys = keys;
    }
    void play() {
        System.out.println("Piano with " + keys + " keys made of " + material);
    }
}

class Guitar extends Instrument {
    int strings;
    Guitar(String name, String material, int strings) {
        super(name, material);
        this.strings = strings;
    }
    void play() {
        System.out.println("Guitar with " + strings + " strings made of " + material);
    }
}

class Drum extends Instrument {
    String type;
    Drum(String name, String material, String type) {
        super(name, material);
        this.type = type;
    }
    void play() {
        System.out.println("Drum type: " + type + " made of " + material);
    }
}

class InstrumentTest {
    public static void main(String[] args) {
        Instrument[] instruments = {
            new Piano("Piano", "Wood", 88),
            new Guitar("Guitar", "Steel", 6),
            new Drum("Drum", "Leather", "Bass Drum")
        };
        for (Instrument i : instruments) {
            i.play();
        }
    }
}
