import java.io.*;
import java.net.*;

public class ClientHandler extends Thread {

    Socket socket;

    public ClientHandler(Socket s) {
        this.socket = s;
    }

    public void run() {
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String msg;
            while ((msg = in.readLine()) != null) {
                System.out.println("Received: " + msg);
            }

        } catch (Exception e) { e.printStackTrace(); }
    }
}