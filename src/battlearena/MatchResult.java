package battlearena;

public record MatchResult(String playerName, String playerType,
                          String computerType, String winner, int rounds) {
    public String toFileLine() {
        return " Player name: "+ playerName + " | " + " Player type: " + playerType + " | " + " Computer type: " + computerType
                + " | " + " Winner: " + winner + " | " + rounds + ": Rounds";
    }
    public String toShowInMenu() {
        return  playerName + ";" + playerType + ";" + computerType
                + ";" +  winner + ";" + rounds ;
    }
}
