package battlearena;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class MatchClient {
    private String host;
    private int port;

    public MatchClient(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public boolean sendMatchResult(MatchRecord record) {
        try (Socket socket = new Socket(host, port);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            out.println(record.toString());
            String response = in.readLine();
            System.out.println("[Server Svar]: " + response);
            return true;
        } catch (IOException e) {
            System.err.println("[Varning] Kunde inte ansluta till MatchServer: " + e.getMessage());
            System.err.println("[Info] Sparar inte resultat via nätverket just nu.");
            return false;
        }
    }
}
