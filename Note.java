public class Note {
    int id;
    String title;
    String content;
    long lastModified;
    int version;
    boolean isSynced;

    public Note(int id, String title, String content,
                long lastModified, int version, boolean isSynced) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.lastModified = lastModified;
        this.version = version;
        this.isSynced = isSynced;
    }

    public String toString() {
        return title;
    }
}