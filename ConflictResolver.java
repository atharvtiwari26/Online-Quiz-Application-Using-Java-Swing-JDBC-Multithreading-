public class ConflictResolver {
    public static Note resolve(Note a, Note b) {
        return (a.lastModified > b.lastModified) ? a : b;
    }
}