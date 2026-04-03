public class MicMonitor {
    public static void startMic() {
        new Thread(() -> {
            while (true) {
                System.out.println("Mic monitoring...");
                try { Thread.sleep(5000); } catch (Exception e) {}
            }
        }).start();
    }
}