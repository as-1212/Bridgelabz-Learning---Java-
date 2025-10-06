import java.util.*;

class VirtualPet {
    private final String petId;
    private String petName;
    private String species;
    private int age;
    private int happiness;
    private int health;
    private String stage;
    private static int totalPetsCreated = 0;
    private static final String[] EVOLUTION_STAGES = {"Egg", "Baby", "Child", "Teen", "Adult", "Elder"};

    public VirtualPet() {
        this("MysteryPet", "Unknown", 0, 50, 50, EVOLUTION_STAGES[0]);
    }

    public VirtualPet(String petName) {
        this(petName, "RandomSpecies", 0, 60, 60, EVOLUTION_STAGES[1]);
    }

    public VirtualPet(String petName, String species) {
        this(petName, species, 2, 70, 70, EVOLUTION_STAGES[2]);
    }

    public VirtualPet(String petName, String species, int age, int happiness, int health, String stage) {
        this.petId = generatePetId();
        this.petName = petName;
        this.species = species;
        this.age = age;
        this.happiness = happiness;
        this.health = health;
        this.stage = stage;
        totalPetsCreated++;
    }

    private static String generatePetId() {
        return "PET-" + UUID.randomUUID().toString().substring(0, 5);
    }

    public void feedPet() {
        health = Math.min(100, health + 10);
        System.out.println(petName + " has been fed. Health: " + health);
    }

    public void playWithPet() {
        happiness = Math.min(100, happiness + 15);
        System.out.println(petName + " played. Happiness: " + happiness);
    }

    public void healPet() {
        health = Math.min(100, health + 20);
        System.out.println(petName + " healed. Health: " + health);
    }

    public void simulateDay() {
        age++;
        happiness = Math.max(0, happiness - 5);
        health = Math.max(0, health - 5);
        evolvePet();
        if (health <= 0) {
            stage = "Ghost";
            System.out.println(petName + " has died and become a Ghost.");
        }
    }

    public void evolvePet() {
        if (stage.equals("Egg") && age >= 1) stage = "Baby";
        else if (stage.equals("Baby") && age >= 2) stage = "Child";
        else if (stage.equals("Child") && age >= 4) stage = "Teen";
        else if (stage.equals("Teen") && age >= 6) stage = "Adult";
        else if (stage.equals("Adult") && age >= 10) stage = "Elder";
    }

    public void getPetStatus() {
        System.out.println("PetID: " + petId + " | Name: " + petName + " | Species: " + species + " | Age: " + age + " | Happiness: " + happiness + " | Health: " + health + " | Stage: " + stage);
    }

    public static int getTotalPetsCreated() {
        return totalPetsCreated;
    }

    public static void main(String[] args) {
        System.out.println("=== Virtual Pet Evolution Simulator ===");
        VirtualPet p1 = new VirtualPet();
        VirtualPet p2 = new VirtualPet("Fluffy");
        VirtualPet p3 = new VirtualPet("Buddy", "Dragon");
        p1.getPetStatus();
        p2.getPetStatus();
        p3.getPetStatus();
        p2.feedPet();
        p2.playWithPet();
        for (int i = 0; i < 5; i++) p2.simulateDay();
        p2.getPetStatus();
        System.out.println("Total Pets Created: " + VirtualPet.getTotalPetsCreated());
    }
}
