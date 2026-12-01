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
        System.out.println("       VÄLKOMMEN TILL BATTLE ARENA        ");
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            System.out.println("\nHUVUDMENY:");
            System.out.println("1. Starta nytt spel");
            System.out.println("2. Visa matchhistorik");
            System.out.println("3. Avsluta");
            System.out.print("Välj ett alternativ (1-3): ");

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
                    System.out.println("Tack för att du spelade Battle Arena!");
                    break;
            }
        }
        scanner.close();
    }

    private static void startNewGame(Scanner scanner, Random random) {
        System.out.print("\nAnge ditt spelarnamn: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print("Namnet får inte vara tomt. Ange namn: ");
            name = scanner.nextLine().trim();
        }

        System.out.println("\nVälj din karaktärstyp:");
        System.out.println("1. Warrior (120 HP, Skada 5-15, Special: Shield Block)");
        System.out.println("2. Mage    (90 HP,  Skada 8-18, Special: Heal Spell)");
        System.out.println("3. Archer   (100 HP, Skada 10-16, Special: Backstab)");
        System.out.print("Ditt val (1-3): ");

        int charChoice = readIntInput(scanner, 1, 3);
        Character playerChar = Game.createCharacter(charChoice, name);

        int opponentChoice = random.nextInt(3) + 1;
        String[] botNames = {"Ares", "Merlin", "Shadow"};
        Character opponentChar = Game.createCharacter(opponentChoice, "Bot " + botNames[opponentChoice - 1]);

        System.out.println("\n------------------------------------------");
        System.out.println("MATCH STARTAR: " + playerChar.getName() + " (" + playerChar.getCharacterType() + ") VS "
                + opponentChar.getName() + " (" + opponentChar.getCharacterType() + ")");
        System.out.println("------------------------------------------");

        Game game = new Game(playerChar, opponentChar);

        while (!game.isGameOver()) {
            game.incrementRound();
            System.out.println("\n--- RUNDA " + game.getRoundCount() + " ---");
            System.out.println(playerChar.getName() + " HP: " + playerChar.getHp() + "/" + playerChar.getMaxHp());
            System.out.println(opponentChar.getName() + " HP: " + opponentChar.getHp() + "/" + opponentChar.getMaxHp());

            System.out.println("\nVälj din handling:");
            System.out.println("1. Attackera");
            System.out.println("2. Specialförmåga");
            System.out.print("Ditt val (1-2): ");

            int actionChoice = readIntInput(scanner, 1, 2);
            ActionType playerAction = (actionChoice == 1) ? ActionType.ATTACK : ActionType.SPECIAL;

            String playerResult = game.executeTurn(playerChar, opponentChar, playerAction);
            System.out.println("> " + playerResult);

            if (opponentChar.isAlive()) {
                ActionType botAction = game.getRandomOpponentAction();
                String botResult = game.executeTurn(opponentChar, playerChar, botAction);
                System.out.println("> " + botResult);
            }
        }

        System.out.println("\n==========================================");
        System.out.println("              MATCHEN ÄR SLUT!            ");
        System.out.println("==========================================");
        System.out.println("Vinnare: " + game.getWinnerName());
        System.out.println(playerChar.getName() + " Slut-HP: " + playerChar.getHp());
        System.out.println(opponentChar.getName() + " Slut-HP: " + opponentChar.getHp());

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
        System.out.println("\n--- MATCHHISTORIK ---");
        try {
            List<MatchRecord> records = HistoryService.loadRecords();
            if (records.isEmpty()) {
                System.out.println("Ingen sparad matchhistorik hittades.");
            } else {
                for (int i = 0; i < records.size(); i++) {
                    System.out.println((i + 1) + ". " + records.get(i).toFormattedString());
                }
            }
        } catch (IOException e) {
            System.err.println("Kunde inte läsa matchhistorik: " + e.getMessage());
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
                    System.out.print("Var god välj ett giltigt nummer (" + min + "-" + max + "): ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Ogiltig inmatning. Skriv en siffra (" + min + "-" + max + "): ");
            }
        }
    }
}
