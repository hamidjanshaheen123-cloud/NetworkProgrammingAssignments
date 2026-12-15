package project_5;
	import java.io.BufferedReader;
	import java.io.IOException;
	import java.io.InputStreamReader;
	import java.io.PrintWriter;
	import java.net.ConnectException;
	import java.net.InetAddress;
	import java.net.InetSocketAddress;
	import java.net.Socket;
	import java.net.SocketTimeoutException;
	import java.net.UnknownHostException;
	import java.util.Scanner;

	public class NetworkConnectionTester {

	    public static String validateHost(String host) {
	        if (host == null || host.isBlank()) {
	            throw new IllegalArgumentException("Hostname cannot be empty or blank.");
	        }
	        return host.trim();
	    }

	    public static int parseAndValidatePort(String portInput) {
	        if (portInput == null || portInput.isBlank()) {
	            throw new IllegalArgumentException("Port cannot be empty.");
	        }
	        int port = Integer.parseInt(portInput.trim());
	        if (port < 0 || port > 65535) {
	            throw new IllegalArgumentException("Port must be between 0 and 65535.");
	        }
	        return port;
	    }

	    public static int parseAndValidateTimeout(String timeoutInput) {
	        if (timeoutInput == null || timeoutInput.isBlank()) {
	            throw new IllegalArgumentException("Timeout cannot be empty.");
	        }
	        int timeoutMs = Integer.parseInt(timeoutInput.trim());
	        if (timeoutMs <= 0) {
	            throw new IllegalArgumentException("Timeout must be greater than 0 milliseconds.");
	        }
	        return timeoutMs;
	    }

	    public static InetAddress resolveHost(String host) throws UnknownHostException {
	        return InetAddress.getByName(host);
	    }

	    public static void testTcpConnection(InetAddress address, int port, int timeoutMs) throws IOException {
	        InetSocketAddress endpoint = new InetSocketAddress(address, port);

	        try (
	            Socket socket = new Socket();
	        ) {
	            socket.connect(endpoint, timeoutMs);
	            socket.setSoTimeout(timeoutMs);

	            System.out.println("\n[User Info] Connected successfully to "
	                    + address.getHostAddress() + " on port " + port + ".");
	            System.out.println("[Developer Diagnostic] Socket connected: host="
	                    + address.getHostName() + ", ip=" + address.getHostAddress()
	                    + ", port=" + port + ", connectTimeoutMs=" + timeoutMs
	                    + ", soTimeoutMs=" + socket.getSoTimeout());

	            // Optional lightweight check if streams can be opened safely
	            try (
	                BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
	                PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)
	            ) {
	                writer.println("PING");
	                String response = reader.readLine();
	                System.out.println("[User Info] Server response: "
	                        + (response != null ? response : "No line response received."));
	            } catch (SocketTimeoutException readTimeoutEx) {
	                System.out.println("[User Info] Connection succeeded, but reading response timed out after "
	                        + timeoutMs + " ms.");
	                System.out.println("[Developer Diagnostic] Read SocketTimeoutException: "
	                        + readTimeoutEx.getClass().getName() + " - " + readTimeoutEx.getMessage());
	            }
	        }
	    }

	    public static void main(String[] args) {
	        try (Scanner scanner = new Scanner(System.in)) {
	            System.out.print("Enter hostname (e.g., example.com or localhost): ");
	            String rawHost = scanner.nextLine();

	            System.out.print("Enter port (0 - 65535): ");
	            String rawPort = scanner.nextLine();

	            System.out.print("Enter timeout in milliseconds (e.g., 3000): ");
	            String rawTimeout = scanner.nextLine();

	            try {
	                String host = validateHost(rawHost);
	                int port = parseAndValidatePort(rawPort);
	                int timeoutMs = parseAndValidateTimeout(rawTimeout);

	                InetAddress address = resolveHost(host);
	                System.out.println("[User Info] Resolved host '" + host + "' to IP: " + address.getHostAddress());

	                testTcpConnection(address, port, timeoutMs);

	            } catch (NumberFormatException ex) {
	                System.out.println("\n[User Info] Please enter valid numeric values for port and timeout.");
	                System.out.println("[Developer Diagnostic] Type=" + ex.getClass().getName()
	                        + ", Message=" + ex.getMessage());
	                ex.printStackTrace(System.err);

	            } catch (IllegalArgumentException ex) {
	                System.out.println("\n[User Info] Invalid input: " + ex.getMessage());
	                System.out.println("[Developer Diagnostic] Type=" + ex.getClass().getName()
	                        + ", Message=" + ex.getMessage());
	                ex.printStackTrace(System.err);

	            } catch (UnknownHostException ex) {
	                System.out.println("\n[User Info] Could not find the host. Check the hostname and internet/DNS connection.");
	                System.out.println("[Developer Diagnostic] Type=" + ex.getClass().getName()
	                        + ", Host=" + rawHost + ", Message=" + ex.getMessage());
	                ex.printStackTrace(System.err);

	            } catch (SocketTimeoutException ex) {
	                System.out.println("\n[User Info] Connection attempt timed out. The server may be slow or unreachable.");
	                System.out.println("[Developer Diagnostic] Type=" + ex.getClass().getName()
	                        + ", Port=" + rawPort + ", TimeoutMs=" + rawTimeout + ", Message=" + ex.getMessage());
	                ex.printStackTrace(System.err);

	            } catch (ConnectException ex) {
	                System.out.println("\n[User Info] Connection was refused by the target host on that port.");
	                System.out.println("[Developer Diagnostic] Type=" + ex.getClass().getName()
	                        + ", Port=" + rawPort + ", Message=" + ex.getMessage());
	                ex.printStackTrace(System.err);

	            } catch (IOException ex) {
	                System.out.println("\n[User Info] A network or I/O error occurred while testing the connection.");
	                System.out.println("[Developer Diagnostic] Type=" + ex.getClass().getName()
	                        + ", Message=" + ex.getMessage());
	                ex.printStackTrace(System.err);
	            }
	        }
	    }
	}


