abstract class Animal {
    protected String name;
    protected String habitat;

    public Animal(String name, String habitat) {
        this.name = name;
        this.habitat = habitat;
    }

    public abstract void eat();
}

interface Soundable {
    void makeSound();
}

class Dog extends Animal implements Soundable {
    public Dog(String name, String habitat) {
        super(name, habitat);
    }

    @Override
    public void eat() {
        System.out.println(name + " eats bones and meat.");
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof Woof!");
    }
}

public class AnimalDemo {
    public static void main(String[] args) {
        Dog d = new Dog("Tommy", "Domestic");
        d.eat();
        d.makeSound();
    }
}
