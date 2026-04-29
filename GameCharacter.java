/**
 * Abstract base class for all RPG characters.
 */
public abstract class GameCharacter {

    private String name;
    private int hp;
    private int attackPower;

    public GameCharacter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getAttackPower() {
        return attackPower;
    }

    // Setters
    public void setHp(int hp) {
        if (hp >= 0) {
            this.hp = hp;
        } else {
            System.out.println("HP cannot be negative.");
        }
    }

    // Concrete method
    public void rest() {
        hp += 10;
        System.out.println(name + " rested and restored 10 HP.");
    }

    // Abstract methods
    public abstract void attack();

    public abstract String describeClass();
}