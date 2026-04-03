import java.net.Socket;
import java.io.PrintWriter;
import java.util.List;

public class SyncService extends Thread {

    public void run() {
        while (true) {
            try {
                Thread.sleep(5000);

                if (NetworkManager.isOnline()) {
                    List<Note> notes = NoteDAO.getAll();

                    for (Note n : notes) {
                        if (!n.isSynced) {
                            try (Socket s = new Socket("127.0.0.1", 5000);
                                 PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {

                                out.println(n.title + "|" + n.content);
                                NoteDAO.markSynced(n.id);

                            } catch (Exception e) {
                                System.out.println("Server down");
                            }
                        }
                    }
                }

            } catch (Exception e) { e.printStackTrace(); }
        }
    }
}