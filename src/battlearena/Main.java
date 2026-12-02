package battlearena;

import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("==========================================");
        System.out.println("       WELCOME TO BATTLE ARENA        ");
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            System.out.println("\nMAIN MENU:");
            System.out.println("1. Start a new game");
            System.out.println("2. Show Match History");
            System.out.println("3. Quit");
            System.out.print("Choose between (1-3): ");

            int choice = readIntInput(scanner, 1, 3);

            switch (choice) {
                case 1:
                    startNewGame(scanner, random);
                    break;
                case 2:
                    showHistory();
                    break;
                case 3:
                    running = false;
                    System.out.println("Thank you for playing Battle Arena!");
                    break;
            }
        }
        scanner.close();
    }

    private static void startNewGame(Scanner scanner, Random random) {
        System.out.print("\nEnter your player name: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("This name is invalid. Enter name: ");
            name = scanner.nextLine().trim();
        }

        System.out.println("\nChoose your character type:");
        System.out.println("1. Warrior (120 HP, Damage 5-15, Special: Shield Block)");
        System.out.println("2. Mage    (90 HP,  Damage 8-18, Special: Heal Spell)");
        System.out.println("3. Archer   (100 HP, Damage 10-16, Special: Backstab)");
        System.out.print("Your choice (1-3): ");

        int charChoice = readIntInput(scanner, 1, 3);
        Character playerChar = Game.createCharacter(charChoice, name);

        int opponentChoice = random.nextInt(3) + 1;
        String[] botNames = {"Ares", "Merlin", "Shadow"};
        Character opponentChar = Game.createCharacter(opponentChoice, "Bot " + botNames[opponentChoice - 1]);

        System.out.println("\n------------------------------------------");
        System.out.println("MATCH STARTS: " + playerChar.getName() + " (" + playerChar.getCharacterType() + ") VS "
                + opponentChar.getName() + " (" + opponentChar.getCharacterType() + ")");
        System.out.println("------------------------------------------");

        Game game = new Game(playerChar, opponentChar);

        while (!game.isGameOver()) {
            game.incrementRound();
            System.out.println("\n--- ROUND " + game.getRoundCount() + " ---");
            System.out.println(playerChar.getName() + " HP: " + playerChar.getHp() + "/" + playerChar.getMaxHp());
            System.out.println(opponentChar.getName() + " HP: " + opponentChar.getHp() + "/" + opponentChar.getMaxHp());

            System.out.println("\nChoose your move:");
            System.out.println("1. Attack");
            System.out.println("2. Special ability");
            System.out.print("Your choice (1-2): ");

            int actionChoice = readIntInput(scanner, 1, 2);
            ActionType playerAction = (actionChoice == 1) ? ActionType.ATTACK : ActionType.SPECIAL;

            String playerResult = game.executeTurn(playerChar, opponentChar, playerAction);
            System.out.println("> " + playerResult);
            System.out.println(
                playerChar.getName() + " HP: " +
                    playerChar.getHp() + "/" +
                    playerChar.getMaxHp());
            System.out.println(
                opponentChar.getName() + " HP: " +
                    opponentChar.getHp() + "/" +
                    opponentChar.getMaxHp());

            if (opponentChar.isAlive()) {
                ActionType botAction = game.getRandomOpponentAction();
                String botResult = game.executeTurn(opponentChar, playerChar, botAction);
                System.out.println("> " + botResult);
                System.out.println(
                    playerChar.getName() + " HP: " +
                        playerChar.getHp() + "/" +
                        playerChar.getMaxHp());
                System.out.println(
                    opponentChar.getName() + " HP: " +
                        opponentChar.getHp() + "/" +
                        opponentChar.getMaxHp());
            }
        }

        System.out.println("\n==========================================");
        System.out.println("              THE MATCH HAS ENDED!            ");
        System.out.println("==========================================");
        System.out.println("Winner: " + game.getWinnerName());
        System.out.println(playerChar.getName() + " HP left: " + playerChar.getHp());
        System.out.println(opponentChar.getName() + " HP left: " + opponentChar.getHp());

        MatchRecord record = new MatchRecord(
                playerChar.getName(),
                playerChar.getCharacterType(),
                opponentChar.getCharacterType(),
                game.getWinnerName(),
                game.getRoundCount()
        );

        MatchClient client = new MatchClient("localhost", 8080);
        client.sendMatchResult(record);
    }

    private static void showHistory() {
        System.out.println("\n--- MATCH HISTORY ---");
        try {
            List<MatchRecord> records = HistoryService.loadRecords();
            if (records.isEmpty()) {
                System.out.println("No saved match history was found.");
            } else {
                for (int i = 0; i < records.size(); i++) {
                    System.out.println((i + 1) + ". " + records.get(i).toFormattedString());
                }
            }
        } catch (IOException e) {
            System.err.println("Could not read the match history: " + e.getMessage());
        }
    }

    private static int readIntInput(Scanner scanner, int min, int max) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int choice = Integer.parseInt(input);
                if (choice >= min && choice <= max) {
                    return choice;
                } else {
                    System.out.print("Choose a valid number (" + min + "-" + max + "): ");
                }
            } catch (NumberFormatException e) {
                System.out.print("invalid input, enter a number (" + min + "-" + max + "): ");
            }
        }
    }
}
