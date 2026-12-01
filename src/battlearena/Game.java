package battlearena;

import java.util.Random;

public class Game {
    private Character player;
    private Character opponent;
    private int roundCount;
    private Random random;

    public Game(Character player, Character opponent) {
        this.player = player;
        this.opponent = opponent;
        this.roundCount = 0;
        this.random = new Random();
    }

    public Character getPlayer() {
        return player;
    }

    public Character getOpponent() {
        return opponent;
    }

    public int getRoundCount() {
        return roundCount;
    }

    public void incrementRound() {
        this.roundCount++;
    }

    public String executeTurn(Character attacker, Character defender, ActionType action) {
        if (action == ActionType.ATTACK) {
            int damage = attacker.attack(defender);
            return attacker.getName() + " attackerar " + defender.getName() + " och gör " + damage + " skada!";
        } else if (action == ActionType.SPECIAL) {
            return attacker.useSpecialAbility(defender);
        }
        return "Okänd handling.";
    }

    public ActionType getRandomOpponentAction() {
        ActionType[] actions = ActionType.values();
        return actions[random.nextInt(actions.length)];
    }

    public boolean isGameOver() {
        return !player.isAlive() || !opponent.isAlive();
    }

    public String getWinnerName() {
        if (!player.isAlive() && !opponent.isAlive()) {
            return "Oavgjort";
        } else if (player.isAlive()) {
            return player.getName();
        } else if (opponent.isAlive()) {
            return opponent.getName() + " (Datorn)";
        }
        return "Ingen vinnare";
    }

    public static Character createCharacter(int typeChoice, String name) {
        switch (typeChoice) {
            case 1:
                return new Warrior(name);
            case 2:
                return new Mage(name);
            case 3:
                return new Archer(name);
            default:
                throw new IllegalArgumentException("Ogiltigt karaktärsval: " + typeChoice);
        }
    }
}