import java.net.*;
import java.util.*;

public class Server {

    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(5000)) {

            System.out.println("Server running...");

            while (true) {
                Socket socket = server.accept();
                new ClientHandler(socket).start();
            }

        } catch (Exception e) { e.printStackTrace(); }
    }
}