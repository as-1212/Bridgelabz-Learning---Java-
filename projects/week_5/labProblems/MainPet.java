import java.util.*;

final class PetSpecies {
    private final String speciesName;
    private final String[] evolutionStages;
    private final int maxLifespan;
    private final String habitat;

    public PetSpecies(String speciesName, String[] evolutionStages, int maxLifespan, String habitat) {
        if (speciesName == null || speciesName.isEmpty() || evolutionStages == null || evolutionStages.length == 0 || maxLifespan <= 0 || habitat == null || habitat.isEmpty()) {
            throw new IllegalArgumentException("Invalid species data");
        }
        this.speciesName = speciesName;
        this.evolutionStages = Arrays.copyOf(evolutionStages, evolutionStages.length);
        this.maxLifespan = maxLifespan;
        this.habitat = habitat;
    }

    public String getSpeciesName() { return speciesName; }
    public String[] getEvolutionStages() { return Arrays.copyOf(evolutionStages, evolutionStages.length); }
    public int getMaxLifespan() { return maxLifespan; }
    public String getHabitat() { return habitat; }
}

class VirtualPet {
    private final String petId;
    private final PetSpecies species;
    private final long birthTimestamp;
    private String petName;
    private int age;
    private int happiness;
    private int health;
    protected static final String[] DEFAULT_EVOLUTION_STAGES = {"Baby", "Teen", "Adult"};
    static final int MAX_HAPPINESS = 100;
    static final int MAX_HEALTH = 100;
    public static final String PET_SYSTEM_VERSION = "2.0";

    public VirtualPet() {
        this("Defaulty", new PetSpecies("Default", DEFAULT_EVOLUTION_STAGES, 50, "Forest"), 1, 50, 50);
    }

    public VirtualPet(String name) {
        this(name, new PetSpecies("Default", DEFAULT_EVOLUTION_STAGES, 50, "Forest"), 1, 60, 60);
    }

    public VirtualPet(String name, PetSpecies species) {
        this(name, species, 1, 60, 60);
    }

    public VirtualPet(String name, PetSpecies species, int age, int happiness, int health) {
        this.petId = UUID.randomUUID().toString();
        this.species = species;
        this.birthTimestamp = System.currentTimeMillis();
        setPetName(name);
        setAge(age);
        setHappiness(happiness);
        setHealth(health);
    }

    public String getPetName() { return petName; }
    public void setPetName(String petName) { this.petName = petName; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public int getHappiness() { return happiness; }
    public void setHappiness(int happiness) { this.happiness = validateStat(happiness, MAX_HAPPINESS); }
    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = validateStat(health, MAX_HEALTH); }

    public void feedPet(String foodType) {
        int bonus = calculateFoodBonus(foodType);
        modifyHealth(bonus);
    }

    public void playWithPet(String gameType) {
        int bonus = calculateGameEffect(gameType);
        modifyHappiness(bonus);
    }

    protected int calculateFoodBonus(String foodType) {
        if ("meat".equalsIgnoreCase(foodType)) return 20;
        if ("fruit".equalsIgnoreCase(foodType)) return 10;
        return 5;
    }

    protected int calculateGameEffect(String gameType) {
        if ("fetch".equalsIgnoreCase(gameType)) return 15;
        if ("race".equalsIgnoreCase(gameType)) return 20;
        return 5;
    }

    private void modifyHappiness(int value) { this.happiness = Math.min(MAX_HAPPINESS, happiness + value); }
    private void modifyHealth(int value) { this.health = Math.min(MAX_HEALTH, health + value); }
    private int validateStat(int stat, int max) { return Math.max(0, Math.min(max, stat)); }

    @Override
    public String toString() {
        return "Pet: " + petName + ", Species: " + species.getSpeciesName() + ", Happiness: " + happiness + ", Health: " + health;
    }
}

public class MainPet {
    public static void main(String[] args) {
        PetSpecies dragonSpecies = new PetSpecies("Dragon", new String[]{"Egg", "Hatchling", "Adult"}, 100, "Cave");
        VirtualPet pet = new VirtualPet("Fluffy", dragonSpecies);
        System.out.println(pet);
        pet.feedPet("meat");
        pet.playWithPet("race");
        System.out.println("After activities: " + pet);
    }
}
