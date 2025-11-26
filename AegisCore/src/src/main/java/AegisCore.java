import java.io.IOException;
import java.nio.file.*;
import java.util.HashMap;
import java.util.Map;

public class AegisCore {
    // Heuristic Threshold: 3 modifications in 1 second = Anomalous
    private static final int THRESHOLD = 3;
    private static final long TIME_WINDOW_MS = 1000;

    private static Map<String, Integer> eventCounter = new HashMap<>();
    private static long lastCheckTime = System.currentTimeMillis();

    public static void main(String[] args) throws IOException, InterruptedException {
        Path path = Paths.get("."); // Monitors current directory
        WatchService watchService = FileSystems.getDefault().newWatchService();

        path.register(watchService,
                StandardWatchEventKinds.ENTRY_CREATE,
                StandardWatchEventKinds.ENTRY_MODIFY,
                StandardWatchEventKinds.ENTRY_DELETE);

        System.out.println(" ️ AEGIS CORE: File Integrity Monitor Active...");
        System.out.println("   [Mode: Heuristic Analysis | Target: " + path.toAbsolutePath() + "]");

        while (true) {
            WatchKey key = watchService.take();
            for (WatchEvent<?> event : key.pollEvents()) {
                System.out.println("[LOG] " + event.kind() + ": " + event.context());
                analyzeBehavior();
            }
            key.reset();
        }
    }

    private static void analyzeBehavior() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastCheckTime > TIME_WINDOW_MS) {
            eventCounter.clear();
            lastCheckTime = currentTime;
        }
        eventCounter.put("hits", eventCounter.getOrDefault("hits", 0) + 1);

        if (eventCounter.get("hits") >= THRESHOLD) {
            System.err.println("\n[ALERT] Rapid file modification detected! Potential Ransomware activity.\n");
            eventCounter.clear();
        }
    }
}