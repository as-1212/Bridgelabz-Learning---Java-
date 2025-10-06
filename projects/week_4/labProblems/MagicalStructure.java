import java.util.Scanner;
abstract class MagicalStructure {
    protected String structureName;
    protected int magicPower;
    protected String location;
    protected boolean isActive;

    public MagicalStructure() {
        this("Unknown Structure", 10, "Unknown", true);
    }

    public MagicalStructure(String structureName) {
        this(structureName, 20, "DefaultLand", true);
    }

    public MagicalStructure(String structureName, int magicPower, String location, boolean isActive) {
        this.structureName = structureName;
        this.magicPower = magicPower;
        this.location = location;
        this.isActive = isActive;
    }

    public abstract void castMagicSpell();

    public void displayInfo() {
        System.out.println(structureName + " | Power: " + magicPower + " | Location: " + location + " | Active: " + isActive);
    }
}

class WizardTower extends MagicalStructure {
    private int spellCapacity;
    private String[] knownSpells;

    public WizardTower(String name, int spellCapacity) {
        super(name, 50, "Mountain", true);
        this.spellCapacity = spellCapacity;
        this.knownSpells = new String[]{"Fireball", "Lightning"};
    }

    @Override
    public void castMagicSpell() {
        System.out.println(structureName + " casts " + knownSpells[0] + " with power " + magicPower);
    }
}

class EnchantedCastle extends MagicalStructure {
    private int defenseRating;
    private boolean hasDrawbridge;

    public EnchantedCastle(String name, int defenseRating, boolean hasDrawbridge) {
        super(name, 40, "Valley", true);
        this.defenseRating = defenseRating;
        this.hasDrawbridge = hasDrawbridge;
    }

    @Override
    public void castMagicSpell() {
        System.out.println(structureName + " casts Protective Barrier with defense " + defenseRating);
    }
}

class MysticLibrary extends MagicalStructure {
    private int bookCount;

    public MysticLibrary(String name, int bookCount) {
        super(name, 30, "Forest", true);
        this.bookCount = bookCount;
    }

    @Override
    public void castMagicSpell() {
        System.out.println(structureName + " unlocks wisdom with " + bookCount + " books");
    }
}

class DragonLair extends MagicalStructure {
    private String dragonType;

    public DragonLair(String name, String dragonType) {
        super(name, 70, "Cave", true);
        this.dragonType = dragonType;
    }

    @Override
    public void castMagicSpell() {
        System.out.println(structureName + " unleashes dragon breath of " + dragonType);
    }
}

public class KingdomManager {
    public static void main(String[] args) {
        System.out.println("=== Medieval Kingdom Builder ===");
        MagicalStructure t1 = new WizardTower("Tower of Flames", 5);
        MagicalStructure c1 = new EnchantedCastle("Royal Castle", 100, true);
        MagicalStructure l1 = new MysticLibrary("Ancient Library", 200);
        MagicalStructure d1 = new DragonLair("Dragon Cave", "Fire Dragon");
        t1.displayInfo();
        c1.displayInfo();
        l1.displayInfo();
        d1.displayInfo();
        t1.castMagicSpell();
        c1.castMagicSpell();
        l1.castMagicSpell();
        d1.castMagicSpell();
    }
}
