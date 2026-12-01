package battlearena;

public record MatchResult(String playerName, String playerType,
                          String computerType, String winner, int rounds) {
    public String toFileLine() {
        return "Spelare namn : " playerName + " | "  "Spelare Tip : " + playerType + " | " +  "Data tip : " computerType
                + " | " + winner + " | " + rounds + " rounds";
    }
}
