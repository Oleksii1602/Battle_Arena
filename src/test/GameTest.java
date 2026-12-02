package test;

import battlearena.ActionType;
import battlearena.Game;
import battlearena.Mage;
import battlearena.Warrior;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GameTest {
    private Warrior warrior;
    private Mage mage;
    private Game engine;

    @BeforeEach
    void setUp() {
        warrior = new Warrior("Maximus");
        mage = new Mage("Merlin");
        engine = new Game(warrior, mage);
    }

    @Test
    @DisplayName("Test 1: Attack ska minska motståndarens HP")
    void testAttackDecreasesHp() {
        int initialHp = mage.getHp();
        engine.executeTurn(warrior, mage, ActionType.ATTACK);
        assertTrue(mage.getHp() < initialHp, "Motståndarens HP ska minska efter en attack.");
    }

    @Test
    @DisplayName("Test 2: HP får aldrig gå under 0")
    void testHpNeverBelowZero() {
        mage.takeDamage(500);
        assertEquals(0, mage.getHp(), "HP ska stanna på 0 och inte bli negativt.");
    }

    @Test
    @DisplayName("Test 3: Heal får inte överstiga max HP")
    void testHealNotExceedMaxHp() {
        mage.heal(50);
        assertEquals(mage.getMaxHp(), mage.getHp(), "Heal ska inte höja HP över max HP.");
    }

    @Test
    @DisplayName("Test 4: Specialförmåga för Mage (Heal) återställer HP korrekt efter skada")
    void testMageSpecialHeal() {
        mage.takeDamage(30);
        int hpAfterDamage = mage.getHp();
        engine.executeTurn(mage, warrior, ActionType.SPECIAL);
        assertTrue(mage.getHp() > hpAfterDamage, "Mage ska återfå HP efter specialförmåga.");
    }

    @Test
    @DisplayName("Test 5: Rätt vinnare ska koras när en karaktär når 0 HP")
    void testCorrectWinnerDetermined() {
        mage.takeDamage(100); // Slår ut Mage
        assertTrue(engine.isGameOver(), "Spelet ska vara slut när en karaktär har 0 HP.");
        assertEquals("Maximus", engine.getWinnerName(), "Warrior ska koras som vinnare.");
    }
}