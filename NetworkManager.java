import java.net.InetAddress;

public class NetworkManager {
    public static boolean isOnline() {
        try {
            return InetAddress.getByName("google.com").isReachable(2000);
        } catch (Exception e) {
            return false;
        }
    }
}