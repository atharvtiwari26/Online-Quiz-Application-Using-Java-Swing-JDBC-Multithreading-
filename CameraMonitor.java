public class CameraMonitor {
    public static void startCamera() {
        new Thread(() -> {
            while (true) {
                System.out.println("Camera active...");
                try { Thread.sleep(5000); } catch (Exception e) {}
            }
        }).start();
    }
}