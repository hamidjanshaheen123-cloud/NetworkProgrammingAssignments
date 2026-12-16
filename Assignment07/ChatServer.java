
	package project_7;

	import java.io.BufferedReader;
	import java.io.IOException;
	import java.io.InputStreamReader;
	import java.io.PrintWriter;
	import java.net.ServerSocket;
	import java.net.Socket;
	import java.util.Map;
	import java.util.Set;
	import java.util.concurrent.ConcurrentHashMap;
	import java.util.concurrent.ExecutorService;
	import java.util.concurrent.Executors;

	public class ChatServer {

	    private static final int PORT = 5000;
	    private static final int POOL_SIZE = 10;

	    // Thread-safe map: username -> client writer
	    private final Map<String, PrintWriter> clients = new ConcurrentHashMap<>();
	    private final ExecutorService pool = Executors.newFixedThreadPool(POOL_SIZE);

	    public void start() {
	        System.out.println("[SERVER] Starting TCP Chat Server on port " + PORT + "...");
	        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
	            System.out.println("[SERVER] Listening for incoming client connections...");
	            while (true) {
	                Socket clientSocket = serverSocket.accept();
	                System.out.println("[SERVER] Accepted connection from "
	                        + clientSocket.getRemoteSocketAddress()
	                        + " | Active count: " + clients.size());
	                pool.submit(new ClientHandler(clientSocket));
	            }
	        } catch (IOException ex) {
	            System.out.println("[SERVER ERROR] " + ex.getMessage());
	        } finally {
	            pool.shutdown();
	        }
	    }

	    private void broadcast(String message, String excludeUser) {
	        for (Map.Entry<String, PrintWriter> entry : clients.entrySet()) {
	            String user = entry.getKey();
	            if (excludeUser == null || !user.equals(excludeUser)) {
	                entry.getValue().println(message);
	            }
	        }
	    }

	    private class ClientHandler implements Runnable {
	        private final Socket socket;
	        private String username;
	        private PrintWriter out;

	        ClientHandler(Socket socket) {
	            this.socket = socket;
	        }

	        @Override
	        public void run() {
	            String workerName = Thread.currentThread().getName();
	            try (
	                socket;
	                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
	                PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)
	            ) {
	                this.out = writer;
	                out.println("INFO Welcome! Please register using: JOIN <username>");

	                String line;
	                while ((line = in.readLine()) != null) {
	                    line = line.trim();
	                    if (line.isEmpty()) {
	                        continue;
	                    }

	                    if (line.toUpperCase().startsWith("JOIN ")) {
	                        handleJoin(line.substring(5).trim(), workerName);
	                    } else if (line.toUpperCase().startsWith("MSG ")) {
	                        handleMessage(line.substring(4).trim());
	                    } else if (line.equalsIgnoreCase("USERS")) {
	                        handleUsers();
	                    } else if (line.equalsIgnoreCase("QUIT")) {
	                        out.println("BYE Disconnected from chat server.");
	                        break;
	                    } else {
	                        out.println("ERROR Unknown command. Use: JOIN <name>, MSG <text>, USERS, QUIT");
	                    }
	                }
	            } catch (IOException ex) {
	                System.out.println("[HANDLER] Connection error for "
	                        + (username != null ? username : socket.getRemoteSocketAddress())
	                        + " on " + workerName + ": " + ex.getMessage());
	            } finally {
	                cleanupClient(workerName);
	            }
	        }

	        private void handleJoin(String requestedName, String workerName) {
	            if (requestedName.isEmpty() || requestedName.contains(" ")) {
	                out.println("ERROR Invalid username. Use a single word without spaces.");
	                return;
	            }
	            if (username != null) {
	                out.println("ERROR You are already joined as " + username);
	                return;
	            }
	            PrintWriter existing = clients.putIfAbsent(requestedName, out);
	            if (existing != null) {
	                out.println("ERROR Username '" + requestedName + "' is already in use.");
	            } else {
	                this.username = requestedName;
	                System.out.println("[JOIN] " + username + " joined via " + workerName
	                        + " | Online users: " + clients.size());
	                out.println("OK Joined as " + username);
	                broadcast("INFO [" + username + "] joined the chat.", username);
	            }
	        }

	        private void handleMessage(String text) {
	            if (username == null) {
	                out.println("ERROR Please JOIN first before sending messages.");
	                return;
	            }
	            if (text.isEmpty()) {
	                out.println("ERROR Message cannot be empty.");
	                return;
	            }
	            broadcast("MSG [" + username + "]: " + text, null);
	        }

	        private void handleUsers() {
	            if (username == null) {
	                out.println("ERROR Please JOIN first to view online users.");
	                return;
	            }
	            Set<String> activeUsers = clients.keySet();
	            out.println("USERS (" + activeUsers.size() + "): " + String.join(", ", activeUsers));
	        }

	        private void cleanupClient(String workerName) {
	            if (username != null) {
	                clients.remove(username);
	                System.out.println("[LEAVE] " + username + " disconnected (" + workerName
	                        + ") | Online users: " + clients.size());
	                broadcast("INFO [" + username + "] left the chat.", username);
	            }
	        }
	    }

	    public static void main(String[] args) {
	        new ChatServer().start();
	    }
	}
	
	


