package net.paishofish49.jsonclientcontroller;

import com.google.gson.*;
import net.paishofish49.jsonclientcontroller.commands.Command;
import net.paishofish49.jsonclientcontroller.commands.CommandError;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.commands.MinecraftClientCompatibleCommand;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

import java.io.*;
import java.net.Socket;

public class SocketClientConnection {
    private final Socket socket;
    private BufferedReader in;
    private BufferedWriter out;
    private boolean isOpen;
    private CommandController commandController;

    public SocketClientConnection(Socket socket, CommandController commandController) {
        this.commandController = commandController;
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
                out.write(line/*.replace("\n", "\\n")*/);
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
                try {
                    ArgumentElement args = new ArgumentElement(JsonParser.parseString(line));
                    commandController.handleCommand(this, args);
                } catch (JsonParseException e) {
                    JsonElement errorObject = CommandHelpers.getErrorObject(-1, CommandError.CommandErrorType.INVALID_JSON.create());
                    safeWriteLine(errorObject.toString());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        close();
    }
}
