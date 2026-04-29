public class Archer extends GameCharacter {

    private int arrowCount;

    public Archer(String name, int hp, int attackPower, int arrowCount) {
        super(name, hp, attackPower);
        this.arrowCount = arrowCount;
    }

    // Getter
    public int getArrowCount() {
        return arrowCount;
    }

    // Setter
    public void setArrowCount(int arrowCount) {
        if (arrowCount >= 0) {
            this.arrowCount = arrowCount;
        } else {
            System.out.println("Arrow count cannot be negative.");
        }
    }

    @Override
    public void attack() {
        if (arrowCount > 0) {
            arrowCount--;
            System.out.println(getName() + " shoots an arrow for " + getAttackPower() + " damage!");
        } else {
            System.out.println(getName() + " has no arrows left!");
        }
    }

    @Override
    public String describeClass() {
        return "Archer: " + getName() + " | HP: " + getHp();
    }
}