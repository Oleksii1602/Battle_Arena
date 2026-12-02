package battlearena;

import java.io.Serializable;

public class MatchRecord implements Serializable {
    private String playerName;
    private String playerCharacter;
    private String opponentCharacter;
    private String winner;
    private int totalRounds;

    public MatchRecord(String playerName, String playerCharacter, String opponentCharacter, String winner, int totalRounds) {
        this.playerName = playerName;
        this.playerCharacter = playerCharacter;
        this.opponentCharacter = opponentCharacter;
        this.winner = winner;
        this.totalRounds = totalRounds;
    }

    public String toFormattedString() {
        return String.format("Player: %s (%s) | Opponent: Computer (%s) | Winner: %s | Total rounds: %d",
                playerName, playerCharacter, opponentCharacter, winner, totalRounds);
    }

    @Override
    public String toString() {
        return playerName + ";" + playerCharacter + ";" + opponentCharacter + ";" + winner + ";" + totalRounds;
    }
    
    
    public static MatchRecord fromString(String line) {
        
        String[] parts = line.split(";", -1);
        
        if (parts.length != 5) {return null;}
        try {
            int rounds = Integer.parseInt(parts[4]);
            if (rounds < 1) {return null;}
            return new MatchRecord(parts[0], parts[1], parts[2], parts[3], rounds);
        } catch (NumberFormatException e) {
            return null;
        }
    }
    
}