package project_7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    public static void main(String[] args) {
        System.out.println("Connecting to TCP Chat Server at " + HOST + ":" + PORT + "...");
        try (
            Socket socket = new Socket(HOST, PORT);
            BufferedReader serverIn = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter serverOut = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("Connected to server.");

            // Background thread to receive messages from server
            Thread listenerThread = new Thread(() -> {
                try {
                    String serverMsg;
                    while ((serverMsg = serverIn.readLine()) != null) {
                        System.out.println("\n" + serverMsg);
                        System.out.print("> ");
                    }
                } catch (IOException ex) {
                    System.out.println("\n[DISCONNECTED] Server connection closed.");
                }
            });
            listenerThread.setDaemon(true);
            listenerThread.start();

            System.out.println("Commands: JOIN <username> | MSG <message> | USERS | QUIT");
            while (true) {
                System.out.print("> ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    continue;
                }
                serverOut.println(input);
                if (input.equalsIgnoreCase("QUIT")) {
                    break;
                }
            }
        } catch (IOException ex) {
            System.out.println("[CLIENT ERROR] Could not connect/communicate: " + ex.getMessage());
        }
    }
}