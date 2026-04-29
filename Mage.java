public class Mage extends GameCharacter implements CasterAbility {

    private int mana;

    public Mage(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        this.mana = mana;
    }

    // Getter
    public int getMana() {
        return mana;
    }

    // Setter
    public void setMana(int mana) {
        if (mana >= 0) {
            this.mana = mana;
        } else {
            System.out.println("Mana cannot be negative.");
        }
    }

    @Override
    public void attack() {
        System.out.println(getName() + " casts a magic blast for " + getAttackPower() + " damage!");
    }

    @Override
    public String describeClass() {
        return "Mage: " + getName() + " | HP: " + getHp();
    }

    @Override
    public void castSpell(String spellName) {
        if (mana >= 10) {
            mana -= 10;
            System.out.println(getName() + " casts " + spellName + "!");
        } else {
            System.out.println(getName() + " does not have enough mana.");
        }
    }
}