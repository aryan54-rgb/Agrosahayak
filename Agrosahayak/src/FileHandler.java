
import java.io.*;

public class FileHandler {
    public static void saveAdvice(String data) {
        try (FileWriter fw = new FileWriter("data/advisory_log.txt", true)) {
            fw.write(data + "\n-----------------------\n");
        } catch (IOException e) {
            System.out.println("Error saving advisory: " + e.getMessage());
        }
    }
}
