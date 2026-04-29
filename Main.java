import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Create party
        ArrayList<GameCharacter> party = new ArrayList<>();

        party.add(new Warrior("Aldric", 120, 18, 25));
        party.add(new Mage("Elara", 70, 30, 100));
        party.add(new Archer("Kael", 85, 22, 30));

        // Polymorphic loop
        System.out.println("=== PARTY ROSTER ===");

        for (GameCharacter c : party) {

            System.out.println(c.describeClass());

            c.attack();

            c.rest();

            System.out.println();
        }

        // Interface-specific actions
        System.out.println("=== CASTERS ===");

        for (GameCharacter c : party) {

            if (c instanceof CasterAbility) {

                CasterAbility caster = (CasterAbility) c;

                caster.castSpell("Fireball");

                System.out.println("Mana remaining: " + caster.getMana());
            }
        }

        System.out.println();

        System.out.println("=== DEFENDERS ===");

        for (GameCharacter c : party) {

            if (c instanceof Defendable) {

                Defendable d = (Defendable) c;

                d.block();

                System.out.println("Defense rating: " + d.getDefenseRating());
            }
        }

        // Summary
        int totalHp = 0;
        int casterCount = 0;
        int meleeCount = 0;

        for (GameCharacter c : party) {

            totalHp += c.getHp();

            if (c instanceof CasterAbility) {
                casterCount++;
            } else {
                meleeCount++;
            }
        }

        System.out.println("\n=== PARTY SUMMARY ===");

        System.out.println("Total party members: " + party.size());

        System.out.println("Total HP: " + totalHp);

        System.out.println("Caster count: " + casterCount);

        System.out.println("Melee count: " + meleeCount);

        if (totalHp > 200) {
            System.out.println("Party Status: READY FOR BATTLE!");
        } else {
            System.out.println("Party Status: TOO WEAK!");
        }

        System.out.println("\nDone — all characters processed with the same loop.");
    }
}