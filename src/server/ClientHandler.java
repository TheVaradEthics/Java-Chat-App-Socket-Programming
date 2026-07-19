package server;

import java.io.*;
import java.net.Socket;
import java.util.Set;

public class ClientHandler implements Runnable {
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;
    private String username;
    private Set<ClientHandler> clientHandlers;

    public ClientHandler(Socket socket, Set<ClientHandler> clientHandlers) {
        this.socket = socket;
        this.clientHandlers = clientHandlers;
    }

    @Override
    public void run() {
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            // Ask for username
            out.println("Enter your username:");
            username = in.readLine();
            
            System.out.println(username + " has joined.");
            ChatServer.broadcast("[Server]: " + username + " has joined the chat!", this);

            String message;
            while ((message = in.readLine()) != null) {
                if (message.equalsIgnoreCase("/quit")) {
                    break;
                }
                
                // Private message logic: @username message
                if (message.startsWith("@")) {
                    handlePrivateMessage(message);
                } else {
                    ChatServer.broadcast("[" + username + "]: " + message, this);
                }
            }
        } catch (IOException e) {
            System.err.println("Error in ClientHandler: " + e.getMessage());
        } finally {
            closeConnections();
        }
    }

    private void handlePrivateMessage(String message) {
        String[] parts = message.split(" ", 2);
        if (parts.length < 2) return;
        
        String targetUser = parts[0].substring(1);
        String actualMessage = parts[1];
        
        boolean found = false;
        for (ClientHandler client : clientHandlers) {
            if (client.username.equals(targetUser)) {
                client.sendMessage("[Private from " + username + "]: " + actualMessage);
                found = true;
                break;
            }
        }
        if (!found) {
            this.sendMessage("[Server]: User " + targetUser + " not found.");
        }
    }

    public void sendMessage(String message) {
        out.println(message);
    }

    private void closeConnections() {
        clientHandlers.remove(this);
        ChatServer.broadcast("[Server]: " + username + " has left the chat.", this);
        System.out.println(username + " has disconnected.");
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}