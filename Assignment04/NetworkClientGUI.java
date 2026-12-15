
	package project_4;

	import javax.swing.*;
	import java.awt.*;

	public class NetworkClientGUI extends JFrame {

	    private JTextField hostField;
	    private JTextField portField;
	    private JTextField messageField;

	    private JComboBox<String> protocolBox;

	    private JTextArea logArea;
	    private JLabel statusLabel;

	    private boolean connected = false;

	    public NetworkClientGUI() {

	        setTitle("Java Network Client");
	        setSize(650, 450);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);

	        // Main Panel
	        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
	        mainPanel.setBorder(
	                BorderFactory.createEmptyBorder(10, 10, 10, 10)
	        );

	        // Connection Panel
	        JPanel connectionPanel =
	                new JPanel(new GridLayout(2, 3, 10, 10));

	        hostField = new JTextField("google.com");
	        portField = new JTextField("80");

	        protocolBox = new JComboBox<>(
	                new String[]{"TCP", "UDP", "HTTP", "HTTPS"}
	        );

	        connectionPanel.add(new JLabel("Host:"));
	        connectionPanel.add(new JLabel("Port:"));
	        connectionPanel.add(new JLabel("Protocol:"));

	        connectionPanel.add(hostField);
	        connectionPanel.add(portField);
	        connectionPanel.add(protocolBox);

	        // Buttons
	        JButton connectButton = new JButton("Connect");
	        JButton disconnectButton = new JButton("Disconnect");
	        JButton sendButton = new JButton("Send");
	        JButton clearButton = new JButton("Clear");

	        JPanel buttonPanel = new JPanel(
	                new FlowLayout(FlowLayout.CENTER, 10, 5)
	        );

	        buttonPanel.add(connectButton);
	        buttonPanel.add(disconnectButton);
	        buttonPanel.add(sendButton);
	        buttonPanel.add(clearButton);

	        // Message Log
	        logArea = new JTextArea();
	        logArea.setEditable(false);

	        JScrollPane scrollPane =
	                new JScrollPane(logArea);

	        scrollPane.setBorder(
	                BorderFactory.createTitledBorder("Message Log")
	        );

	        // Message Input
	        messageField = new JTextField();

	        JPanel messagePanel = new JPanel(new BorderLayout(5, 5));
	        messagePanel.add(new JLabel("Message:"), BorderLayout.WEST);
	        messagePanel.add(messageField, BorderLayout.CENTER);

	        // Status
	        statusLabel = new JLabel("Status: Disconnected");

	        JPanel bottomPanel = new JPanel(new BorderLayout());
	        bottomPanel.add(messagePanel, BorderLayout.CENTER);
	        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

	        // Add Components
	        mainPanel.add(connectionPanel, BorderLayout.NORTH);
	        mainPanel.add(scrollPane, BorderLayout.CENTER);

	        JPanel topPanel = new JPanel(new BorderLayout());
	        topPanel.add(buttonPanel, BorderLayout.CENTER);

	        mainPanel.add(topPanel, BorderLayout.SOUTH);

	        add(mainPanel, BorderLayout.CENTER);
	        add(bottomPanel, BorderLayout.SOUTH);

	        // Connect Button
	        connectButton.addActionListener(e -> {

	            String host = hostField.getText().trim();
	            String portText = portField.getText().trim();

	            if (host.isEmpty()) {
	                JOptionPane.showMessageDialog(
	                        this, "Please enter a Host name."
	                );
	                return;
	            }

	            try {
	                int port = Integer.parseInt(portText);

	                if (port < 1 || port > 65535) {
	                    throw new NumberFormatException();
	                }

	                connected = true;

	                statusLabel.setText("Status: Connected");

	                logArea.append(
	                        "Connected to " + host
	                        + " on port " + port
	                        + " using " + protocolBox.getSelectedItem()
	                        + "\n"
	                );

	            } catch (NumberFormatException ex) {

	                JOptionPane.showMessageDialog(
	                        this, "Please enter a valid Port (1-65535)."
	                );
	            }
	        });

	        // Disconnect Button
	        disconnectButton.addActionListener(e -> {

	            if (connected) {

	                connected = false;

	                statusLabel.setText("Status: Disconnected");

	                logArea.append("Disconnected successfully.\n");

	            } else {

	                logArea.append("Already disconnected.\n");
	            }
	        });

	        // Send Button
	        sendButton.addActionListener(e -> {

	            if (!connected) {

	                logArea.append(
	                        "Error: Connect first before sending.\n"
	                );

	                return;
	            }

	            String message = messageField.getText().trim();

	            if (message.isEmpty()) {

	                JOptionPane.showMessageDialog(
	                        this, "Please enter a message."
	                );

	                return;
	            }

	            logArea.append("Sent: " + message + "\n");

	            messageField.setText("");
	        });

	        // Clear Button
	        clearButton.addActionListener(e -> {

	            logArea.setText("");
	            messageField.setText("");
	        });
	    }

	    public static void main(String[] args) {

	        SwingUtilities.invokeLater(() -> {

	            NetworkClientGUI client =
	                    new NetworkClientGUI();

	            client.setVisible(true);
	        });
	    }


}
