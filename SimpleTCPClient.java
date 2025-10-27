import java.io.*;
import java.net.*;

public class SimpleTCPClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 8888); // connect to server
            System.out.println("Connected to server!");

            BufferedReader inputFromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter outputToServer = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));

            // Thread for reading messages from server
            Thread readThread = new Thread(() -> {
                try {
                    String msgFromServer;
                    while ((msgFromServer = inputFromServer.readLine()) != null) {
                        if (msgFromServer.equalsIgnoreCase("exit")) {
                            System.out.println("Server closed connection.");
                            break;
                        }
                        System.out.println("\nServer: " + msgFromServer);
                        System.out.print("You: "); // prompt again
                    }
                } catch (IOException e) {
                    System.out.println("Connection closed.");
                }
            });

            readThread.start();

            // Main thread sends messages to server
            String msgToServer;
            while (true) {
                System.out.print("You: ");
                msgToServer = keyboard.readLine();
                outputToServer.println(msgToServer);

                if (msgToServer.equalsIgnoreCase("exit")) {
                    break;
                }
            }

            socket.close();
            System.out.println("Client closed.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
