interface Printer {
    void connect();
}

interface Scanner {
    void connect();
}

class AllInOneMachine implements Printer, Scanner {
    @Override
    public void connect() {
        System.out.println("All-in-One Machine connected successfully.");
    }
}

public class MachineDemo {
    public static void main(String[] args) {
        Printer p = new AllInOneMachine();
        Scanner s = new AllInOneMachine();
        AllInOneMachine m = new AllInOneMachine();

        p.connect(); // via Printer reference
        s.connect(); // via Scanner reference
        m.connect(); // direct object
    }
}
