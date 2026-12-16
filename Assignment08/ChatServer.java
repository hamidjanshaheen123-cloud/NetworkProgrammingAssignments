package project_8;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ChatServer {

    private static final int PORT = 5000;

    private ServerSocket serverSocket;

    private final ExecutorService threadPool =
            Executors.newFixedThreadPool(20);

    private final ConcurrentMap<String, ClientHandler> users =
            new ConcurrentHashMap<>();

    public void start() {

        try {
            serverSocket = new ServerSocket(PORT);

            System.out.println("Chat Server started on port " + PORT);

            while (!serverSocket.isClosed()) {

                Socket socket = serverSocket.accept();

                System.out.println("New client connected.");

                ClientHandler handler = new ClientHandler(socket, this);

                threadPool.execute(handler);
            }

        } catch (IOException e) {
            System.out.println("Server stopped: " + e.getMessage());
        } finally {
            shutdown();
        }
    }

    public boolean registerUser(String username, ClientHandler handler) {

        return users.putIfAbsent(username, handler) == null;
    }

    public void removeUser(String username) {

        if (username != null) {
            users.remove(username);
            broadcastMessage(username + " left the chat.");
        }
    }

    public void broadcastMessage(String message) {

        for (ClientHandler client : users.values()) {
            client.sendMessage("MSG " + message);
        }
    }

    public String getUserList() {

        return String.join(", ", users.keySet());
    }

    public void shutdown() {

        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        threadPool.shutdownNow();

        System.out.println("Server closed.");
    }

    public static void main(String[] args) {

        ChatServer server = new ChatServer();

        server.start();
    }
}