package battlearena;

public record MatchResult(String playerName, String playerType,
                          String computerType, String winner, int rounds) {
    public String toFileLine() {
        return " Spelare Namn: "+ playerName + " | " + " Spelare Tip : " + playerType + " | " + " Dator Tip : " + computerType
                + " | " + " Vinnare" + winner + " | " + rounds + " rundor";
    }
    public String toShowInMenu() {
        return  playerName + ";" + playerType + ";" + computerType
                + ";" +  winner + ";" + rounds ;
    }
}
