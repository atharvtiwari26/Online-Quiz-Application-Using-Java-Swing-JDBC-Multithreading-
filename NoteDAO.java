import java.sql.*;
import java.util.*;

public class NoteDAO {

    public static void insert(Note n) {
        try (Connection conn = DBConnection.connect()) {
            String sql = "INSERT INTO notes(title, content, last_modified, version, is_synced) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, n.title);
            ps.setString(2, n.content);
            ps.setLong(3, n.lastModified);
            ps.setInt(4, n.version);
            ps.setBoolean(5, n.isSynced);

            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static List<Note> getAll() {
        List<Note> list = new ArrayList<>();

        try (Connection conn = DBConnection.connect()) {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM notes");

            while (rs.next()) {
                list.add(new Note(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("content"),
                        rs.getLong("last_modified"),
                        rs.getInt("version"),
                        rs.getBoolean("is_synced")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }

        return list;
    }

    public static void update(Note n) {
        try (Connection conn = DBConnection.connect()) {
            String sql = "UPDATE notes SET title=?, content=?, last_modified=?, version=?, is_synced=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, n.title);
            ps.setString(2, n.content);
            ps.setLong(3, System.currentTimeMillis());
            ps.setInt(4, n.version + 1);
            ps.setBoolean(5, false);
            ps.setInt(6, n.id);

            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void delete(int id) {
        try (Connection conn = DBConnection.connect()) {
            PreparedStatement ps = conn.prepareStatement("DELETE FROM notes WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void markSynced(int id) {
        try (Connection conn = DBConnection.connect()) {
            PreparedStatement ps = conn.prepareStatement("UPDATE notes SET is_synced=1 WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }
}