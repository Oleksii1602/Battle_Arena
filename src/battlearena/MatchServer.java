package battlearena;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class MatchServer {
    private static final int PORT = 8080;

    public static void main(String[] args) {
        System.out.println("=== MatchServer Starts through the port " + PORT + " ===");
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected: " + clientSocket.getInetAddress());
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Server Error: " + e.getMessage());
        }
    }
}
