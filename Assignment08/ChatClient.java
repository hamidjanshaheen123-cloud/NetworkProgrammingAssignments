
package project_8;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class ChatClient extends JFrame {

    private JTextArea chatArea;
    private JTextField messageField;
    private JTextField usernameField;
    private JButton connectButton;
    private JButton sendButton;

    private Socket socket;
    private BufferedReader input;
    private PrintWriter output;
    private Thread receiverThread;

    public ChatClient() {

        setTitle("Network Programming - Chat Client");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);

        chatArea = new JTextArea();
        chatArea.setEditable(false);

        usernameField = new JTextField(10);
        connectButton = new JButton("Connect");

        messageField = new JTextField();
        sendButton = new JButton("Send");

        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(usernameField);
        topPanel.add(connectButton);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(messageField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(chatArea), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        sendButton.setEnabled(false);
        messageField.setEnabled(false);

        connectButton.addActionListener(e -> connect());
        sendButton.addActionListener(e -> sendMessage());
        messageField.addActionListener(e -> sendMessage());

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                disconnect();
                dispose();
            }
        });
    }

    private void connect() {

        String username = usernameField.getText().trim();

        if (username.isEmpty()) {
            appendMessage("Please enter a username.");
            return;
        }

        connectButton.setEnabled(false);

        new Thread(() -> {

            try {

                if (socket == null || socket.isClosed()) {

                    socket = new Socket("localhost", 5000);

                    input = new BufferedReader(
                            new InputStreamReader(socket.getInputStream()));

                    output = new PrintWriter(
                            socket.getOutputStream(), true);

                    startReceiver();
                }

                output.println("LOGIN " + username);

            } catch (IOException e) {

                appendMessage("Connection failed: " + e.getMessage());

                closeConnection();

                SwingUtilities.invokeLater(() ->
                        connectButton.setEnabled(true));
            }

        }).start();
    }

    private void startReceiver() {

        receiverThread = new Thread(() -> {

            try {

                String message;

                while ((message = input.readLine()) != null) {

                    appendMessage(message);

                    if (message.startsWith("LOGIN_SUCCESS")) {

                        SwingUtilities.invokeLater(() -> {
                            usernameField.setEnabled(false);
                            connectButton.setEnabled(false);
                            sendButton.setEnabled(true);
                            messageField.setEnabled(true);
                        });
                    }

                    if (message.startsWith("ERROR Username")) {

                        SwingUtilities.invokeLater(() -> {
                            usernameField.setEnabled(true);
                            connectButton.setEnabled(true);
                        });
                    }
                }

            } catch (IOException e) {

                appendMessage("Disconnected from server.");

            } finally {

                closeConnection();

                SwingUtilities.invokeLater(() -> {
                    usernameField.setEnabled(true);
                    connectButton.setEnabled(true);
                    sendButton.setEnabled(false);
                    messageField.setEnabled(false);
                });
            }

        });

        receiverThread.setDaemon(true);
        receiverThread.start();
    }


private void sendMessage() {

    String message = messageField.getText().trim();

    if (output != null && !message.isEmpty()) {

        if (message.equalsIgnoreCase("USERS")) {

            output.println("USERS");

        } else if (message.equalsIgnoreCase("PING")) {

            output.println("PING");

        } else if (message.equalsIgnoreCase("QUIT")) {

            output.println("QUIT");

        } else {

            output.println("MSG " + message);
        }

        messageField.setText("");
    }
}


    private void appendMessage(String message) {

        SwingUtilities.invokeLater(() ->
                chatArea.append(message + "\n"));
    }

    private void closeConnection() {

        try {

            if (socket != null && !socket.isClosed()) {
                socket.close();
            }

        } catch (IOException e) {

            System.out.println("Connection cleanup error: "
                    + e.getMessage());

        }
    }

    private void disconnect() {

        if (output != null) {
            output.println("QUIT");
        }

        closeConnection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ChatClient client = new ChatClient();
            client.setVisible(true);

        });
    }
}
