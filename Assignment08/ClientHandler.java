
package project_8;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private Socket socket;
    private ChatServer server;
    private BufferedReader input;
    private PrintWriter output;
    private String username;

    public ClientHandler(Socket socket, ChatServer server) {
        this.socket = socket;
        this.server = server;
    }

    public void sendMessage(String message) {
        if (output != null) {
            output.println(message);
        }
    }

    @Override
    public void run() {

        try {
            input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            output = new PrintWriter(socket.getOutputStream(), true);

            output.println("Welcome! Please LOGIN with your username.");

            String message;

            while ((message = input.readLine()) != null) {

                if (message.startsWith("LOGIN ")) {

                    String requestedName = message.substring(6).trim();

                    if (requestedName.isEmpty()) {
                        output.println("ERROR Invalid username.");
                    } else if (server.registerUser(requestedName, this)) {
                        username = requestedName;
                        output.println("LOGIN_SUCCESS " + username);
                        server.broadcastMessage(username + " joined the chat.");
                    } else {
                        output.println("ERROR Username already exists.");
                    }

                } else if (username == null) {

                    output.println("ERROR Please login first.");

                } else if (message.startsWith("MSG ")) {

                    server.broadcastMessage(username + ": " + message.substring(4));

                } else if (message.equals("USERS")) {

                    output.println("USERS " + server.getUserList());

                } else if (message.equals("PING")) {

                    output.println("PONG");

                } else if (message.equals("QUIT")) {

                    break;

                } else {

                    output.println("ERROR Invalid command.");
                }
            }

        } catch (IOException e) {
            System.out.println("Client disconnected.");
        } finally {

            server.removeUser(username);

            try {
                socket.close();
            } catch (IOException e) {
                System.out.println("Connection cleanup error.");
            }
        }
    }
}
