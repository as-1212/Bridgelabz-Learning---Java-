class Character {
    void attack() { 
        System.out.println("Character attacks"); 
    }
}
class Warrior extends Character {
    void attack() { 
        System.out.println("Warrior attacks with sword and shields!"); 
    }
}
class Mage extends Character {
    void attack() { 
        System.out.println("Mage casts fireball using mana!"); 
    }
}
class Archer extends Character {
    void attack() { 
        System.out.println("Archer shoots arrows from long range!"); 
    }
}
public class GameBattle {
    public static void main(String[] args) {
        Character[] army = { new Warrior(), new Mage(), new Archer() };
        for (Character c : army) c.attack();
    }
}
