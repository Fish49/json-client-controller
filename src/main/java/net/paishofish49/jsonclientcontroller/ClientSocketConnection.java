package net.paishofish49.jsonclientcontroller;

import com.google.gson.JsonObject;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

import java.io.*;
import java.net.Socket;

public class ClientSocketConnection {
    private final Socket socket;
    private BufferedReader in;
    private BufferedWriter out;
    private boolean isOpen;

    public ClientSocketConnection(Socket socket) {
        isOpen = true;
        this.socket = socket;
        try {
            this.in = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
            this.out = new BufferedWriter(new OutputStreamWriter(this.socket.getOutputStream()));
        } catch (IOException e) {
            this.close();
        }
    }

    public void close() {
        isOpen = false;
        try {
            this.in.close();
            this.out.close();
            this.socket.close();
        } catch (Exception ignored) {}
    }

    public boolean isOpen() {
        return isOpen;
    }

    public boolean safeWriteLine(String line) {
        if (isOpen()){
            try {
                out.write(line);
                out.newLine();
                out.flush();
                return true;
            } catch (IOException e) {
                close();
            }
        }
        return false;
    }

    public void serve() {
        try {
            String line;
            while ((line = in.readLine()) != null && isOpen()) {
                JsonObject args = CommandHelpers.fromString(line);
                ServerContext.REGISTRY.getCommand(new ArgumentElement(args), this, ServerContext.CLIENT).execute();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        close();
    }
}
