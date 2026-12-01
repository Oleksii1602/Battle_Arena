package battlearena;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            String rawData = in.readLine();
            if (rawData != null && !rawData.isEmpty()) {
                MatchRecord record = MatchRecord.fromString(rawData);
                if (record != null) {
                    HistoryService.saveRecord(record);
                    out.println("SUCCESS: Matchresultat sparat på servern.");
                } else {
                    out.println("ERROR: Felaktigt dataformat.");
                }
            }
        } catch (IOException e) {
            System.err.println("Fel vid hantering av klient: " + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                System.err.println("Kunde inte stänga socket: " + e.getMessage());
            }
        }
    }
}