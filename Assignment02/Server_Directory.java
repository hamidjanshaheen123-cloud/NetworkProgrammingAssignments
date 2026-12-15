package Server_Directory;

import java.util.ArrayList;
import java.util.HashMap;

public class Server_Directory {

    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<Server> servers = new ArrayList<>();

        // Create five Server objects
        Server s1 = new Server("Google", "8.8.8.8", 53, "DNS");
        Server s2 = new Server("WebServer", "192.168.1.10", 80, "HTTP");
        Server s3 = new Server("SecureWeb", "192.168.1.20", 443, "HTTPS");
        Server s4 = new Server("MailServer", "192.168.1.30", 25, "SMTP");
        Server s5 = new Server("FileServer", "192.168.1.40", 21, "FTP");

        // Add servers to ArrayList
        servers.add(s1);
        servers.add(s2);
        servers.add(s3);
        servers.add(s4);
        servers.add(s5);

        // Display all servers
        System.out.println("===== ALL SERVERS =====");

        for (Server server : servers) {
            System.out.println("Name: " + server.getName());
            System.out.println("Host: " + server.getHost());
            System.out.println("Port: " + server.getPort());
            System.out.println("Protocol: " + server.getProtocol());
            System.out.println("----------------------");
        }

        // Search server by protocol
        System.out.println("\n===== SEARCH BY PROTOCOL =====");

        String searchProtocol = "HTTP";

        for (Server server : servers) {
            if (server.getProtocol().equalsIgnoreCase(searchProtocol)) {
                System.out.println("Server Found!");
                System.out.println("Name: " + server.getName());
                System.out.println("Host: " + server.getHost());
                System.out.println("Port: " + server.getPort());
                System.out.println("Protocol: " + server.getProtocol());
            }
        }

        // Create HashMap
        System.out.println("\n===== SEARCH BY NAME =====");

        HashMap<String, Server> serverMap = new HashMap<>();

        serverMap.put(s1.getName(), s1);
        serverMap.put(s2.getName(), s2);
        serverMap.put(s3.getName(), s3);
        serverMap.put(s4.getName(), s4);
        serverMap.put(s5.getName(), s5);

        // Search server by name
        String searchName = "Google";

        Server foundServer = serverMap.get(searchName);

        if (foundServer != null) {
            System.out.println("Server Found!");
            System.out.println("Name: " + foundServer.getName());
            System.out.println("Host: " + foundServer.getHost());
            System.out.println("Port: " + foundServer.getPort());
            System.out.println("Protocol: " + foundServer.getProtocol());
        } else {
            System.out.println("Server Not Found!");
        }
    }
}