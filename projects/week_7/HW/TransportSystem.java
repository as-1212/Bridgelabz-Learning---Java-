class Vehicle {
    void dispatch() { 
        System.out.println("Generic vehicle dispatched"); 
    }
}
class Bus extends Vehicle {
    void dispatch() { 
        System.out.println("Bus on fixed route, 50 passengers capacity"); 
    }
}
class Taxi extends Vehicle {
    void dispatch() { 
        System.out.println("Taxi door-to-door, fare by distance"); 
    }
}
class Train extends Vehicle {
    void dispatch() { 
        System.out.println("Train scheduled, 10 cars capacity"); 
    }
}
class Bike extends Vehicle {
    void dispatch() { 
        System.out.println("Bike for eco-friendly short trips"); 
    }
}
public class TransportSystem {
    public static void main(String[] args) {
        Vehicle[] fleet = { new Bus(), new Taxi(), new Train(), new Bike() };
        for (Vehicle v : fleet) v.dispatch();
    }
}
