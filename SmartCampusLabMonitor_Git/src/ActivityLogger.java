import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
public class ActivityLogger {
    public static synchronized void log(String message) {
        try (FileWriter writer =
                new FileWriter("activity_log.txt", true)) {
            writer.write(
                LocalDateTime.now()
                + " | "
                + Thread.currentThread().getName()
                + " | "
                + message
                + System.lineSeparator()
            );
        } catch (IOException e) {
            System.out.println("Logging error: " + e.getMessage());
        }
    }
}
