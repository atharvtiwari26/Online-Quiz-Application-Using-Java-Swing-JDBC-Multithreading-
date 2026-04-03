import java.sql.*;

public class DBConnection {
    private static final String URL = "jdbc:sqlite:notes.db";

    public static Connection connect() throws SQLException {
        Connection conn = DriverManager.getConnection(URL);

        Statement stmt = conn.createStatement();
        stmt.execute("CREATE TABLE IF NOT EXISTS notes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT," +
                "content TEXT," +
                "last_modified INTEGER," +
                "version INTEGER," +
                "is_synced BOOLEAN)");

        return conn;
    }
}