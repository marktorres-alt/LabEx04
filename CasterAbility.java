/**
 * Interface for characters that can cast spells.
 */
public interface CasterAbility {

    void castSpell(String spellName);

    int getMana();
}