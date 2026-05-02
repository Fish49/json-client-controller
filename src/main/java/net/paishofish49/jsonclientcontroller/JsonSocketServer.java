package net.paishofish49.jsonclientcontroller;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class JsonSocketServer {
    private static final int PORT = 25566;

    public static void startServer() {
        new Thread(() -> {
            CommandController commandController = new CommandController();
            try (ServerSocket serverSocket = new ServerSocket(PORT)) {
                System.out.println("Server started on port " + PORT);

                while (true) {
                    Socket clientSocket = serverSocket.accept();
                    SocketClientConnection clientSocketConnection = new SocketClientConnection(clientSocket, commandController);
                    new Thread(clientSocketConnection::serve).start();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
