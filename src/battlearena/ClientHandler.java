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
            if (rawData == null || rawData.isEmpty()) {
                out.println("ERROR: No match data received.");
                return;
            }
            MatchRecord record = MatchRecord.fromString(rawData);
            if (record != null) {
                HistoryService.saveRecord(record);
                out.println("SUCCESS: Match result has been saved in the server.");
            } else {
                out.println("ERROR: Wrong data format.");
            }
            
        } catch (IOException e) {
            System.err.println("Error in handling of the client: " + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                System.err.println("Could not close socket: " + e.getMessage());
            }
        }
    }
}