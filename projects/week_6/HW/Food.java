abstract class Food {
    final void prepare() {
        wash();
        cook();
        serve();
    }

    abstract void wash();
    abstract void cook();
    abstract void serve();
}

class Pizza extends Food {
    void wash() { System.out.println("Washing vegetables for pizza"); }
    void cook() { System.out.println("Baking pizza"); }
    void serve() { System.out.println("Serving pizza with cheese"); }
}

class Soup extends Food {
    void wash() { System.out.println("Washing ingredients for soup"); }
    void cook() { System.out.println("Boiling soup"); }
    void serve() { System.out.println("Serving hot soup"); }
}

class FoodTest {
    public static void main(String[] args) {
        Food f1 = new Pizza();
        f1.prepare();
        Food f2 = new Soup();
        f2.prepare();
    }
}
