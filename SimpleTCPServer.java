import java.io.*;
import java.net.*;

public class SimpleTCPServer {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(8888)) {
            System.out.println("Server started. Waiting for client...");

            Socket clientSocket = serverSocket.accept();
            System.out.println("Client connected: " + clientSocket.getInetAddress());

            BufferedReader inputFromClient = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter outputToClient = new PrintWriter(clientSocket.getOutputStream(), true);
            BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));

            // Thread for reading messages from client
            Thread readThread = new Thread(() -> {
                try {
                    String msgFromClient;
                    while ((msgFromClient = inputFromClient.readLine()) != null) {
                        if (msgFromClient.equalsIgnoreCase("exit")) {
                            System.out.println("Client disconnected.");
                            break;
                        }
                        System.out.println("\nClient: " + msgFromClient);
                        System.out.print("You: "); // prompt again
                    }
                } catch (IOException e) {
                    System.out.println("Connection closed.");
                }
            });

            readThread.start();

            // Main thread sends messages to client
            String msgToClient;
            while (true) {
                System.out.print("You: ");
                msgToClient = keyboard.readLine();
                outputToClient.println(msgToClient);

                if (msgToClient.equalsIgnoreCase("exit")) {
                    break;
                }
            }

            clientSocket.close();
            System.out.println("Server closed.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
