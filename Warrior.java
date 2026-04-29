public class Warrior extends GameCharacter implements Defendable {

    private int armorRating;

    public Warrior(String name, int hp, int attackPower, int armorRating) {
        super(name, hp, attackPower);
        this.armorRating = armorRating;
    }

    // Getter
    public int getArmorRating() {
        return armorRating;
    }

    // Setter
    public void setArmorRating(int armorRating) {
        if (armorRating >= 0) {
            this.armorRating = armorRating;
        } else {
            System.out.println("Armor rating cannot be negative.");
        }
    }

    @Override
    public void attack() {
        System.out.println(getName() + " swings a sword for " + getAttackPower() + " damage!");
    }

    @Override
    public String describeClass() {
        return "Warrior: " + getName() + " | HP: " + getHp();
    }

    @Override
    public void block() {
        System.out.println(getName() + " blocks with a shield!");
    }

    @Override
    public int getDefenseRating() {
        return armorRating;
    }
}