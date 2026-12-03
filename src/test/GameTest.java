package test;

import battlearena.ActionType;
import battlearena.Game;
import battlearena.Mage;
import battlearena.Warrior;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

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
    @DisplayName("Test 1: Attack should decrease the opponent's HP")
    void testAttackDecreasesHp() {
        int initialHp = mage.getHp();
        engine.executeTurn(warrior, mage, ActionType.ATTACK);
        assertTrue(mage.getHp() < initialHp, "The opponent's HP should decrease after an attack.");
    }

    @Test
    @DisplayName("Test 2: HP should never go below 0")
    void testHpNeverBelowZero() {
        mage.takeDamage(500);
        assertEquals(0, mage.getHp(), "HP should remain at 0 and never become negative.");
    }
    
    @Test
    @DisplayName("Test 3: Healing should not exceed maximum HP")
    void testHealNotExceedMaxHp() {
        mage.takeDamage(30);
        mage.heal(50);
        assertEquals(mage.getMaxHp(), mage.getHp(), "Healing should not increase HP beyond maximum HP.");
    }
    
    @Test
    @DisplayName("Test 4: Mage's special ability (Heal) should restore HP after taking damage")
    void testMageSpecialHeal() {
        mage.takeDamage(30);
        int hpAfterDamage = mage.getHp();
        engine.executeTurn(mage, warrior, ActionType.SPECIAL);
        assertTrue(mage.getHp() > hpAfterDamage, "Mage should recover HP after using its special ability.");
    }

    @Test
    @DisplayName("Test 5: The correct winner should be declared when a character reaches 0 HP")
    void testCorrectWinnerDetermined() {
        mage.takeDamage(100); // Slår ut Mage
        assertTrue(engine.isGameOver(), "The game should end when a character reaches 0 HP.");
        assertEquals("Maximus", engine.getWinnerName(), "The Warrior should be declared the winner.");
    }
    
    @Test
    @DisplayName("Test 6: Damage should return the actual amount of HP lost.")
    void testActualDamageReturned() {
        mage.takeDamage(85);
        int damage = mage.takeDamage(20);
        assertEquals(5, damage);
        assertEquals(0, mage.getHp());
    }
    
    @Test
    @DisplayName("Test 7: Warrior's shield should halve the next incoming damage")
    void testWarriorShield() {
        warrior.useSpecialAbility(mage);
        int initialHp = warrior.getHp();
        warrior.takeDamage(20);
        assertEquals(initialHp - 10, warrior.getHp());
        assertFalse(warrior.isShieldActive());
    }
}