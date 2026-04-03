import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class NotesUI extends JFrame {

    DefaultListModel<Note> model = new DefaultListModel<>();
    JList<Note> list = new JList<>(model);
    JTextArea content = new JTextArea();
    JTextField title = new JTextField();

    int warningCount = 0;

    public NotesUI() {
        setTitle("Notes App");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        loadNotes();

        JButton save = new JButton("Savennnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnnn");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");

        save.addActionListener(e -> {
            NoteDAO.insert(new Note(0, title.getText(), content.getText(),
                    System.currentTimeMillis(), 1, false));
            loadNotes();
        });

        update.addActionListener(e -> {
            Note n = list.getSelectedValue();
            if (n != null) {
                n.title = title.getText();
                n.content = content.getText();
                NoteDAO.update(n);
                loadNotes();
            }
        });

        delete.addActionListener(e -> {
            Note n = list.getSelectedValue();
            if (n != null) {
                NoteDAO.delete(n.id);
                loadNotes();
            }
        });

        list.addListSelectionListener(e -> {
            Note n = list.getSelectedValue();
            if (n != null) {
                title.setText(n.title);
                content.setText(n.content);
            }
        });

        // Integrity monitoring (focus)
        addWindowFocusListener(new WindowAdapter() {
            public void windowLostFocus(WindowEvent e) {
                warningCount++;
                if (warningCount == 1) {
                    JOptionPane.showMessageDialog(null, "Warning: Don't switch tabs!");
                } else {
                    JOptionPane.showMessageDialog(null, "Logged out!");
                    System.exit(0);
                }
            }
        });

        JPanel right = new JPanel(new BorderLayout());
        right.add(title, BorderLayout.NORTH);
        right.add(new JScrollPane(content), BorderLayout.CENTER);

        JPanel buttons = new JPanel();
        buttons.add(save);
        buttons.add(update);
        buttons.add(delete);

        right.add(buttons, BorderLayout.SOUTH);

        add(new JScrollPane(list), BorderLayout.WEST);
        add(right);

        new SyncService().start();
        CameraMonitor.startCamera();
        MicMonitor.startMic();
    }

    void loadNotes() {
        model.clear();
        List<Note> notes = NoteDAO.getAll();
        for (Note n : notes) model.addElement(n);
    }
}