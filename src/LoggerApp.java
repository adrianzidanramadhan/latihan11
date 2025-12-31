import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LoggerApp {

    public static void main(String[] args) {
        log("Program dimulai");
        log("Proses berjalan");
        log("Program selesai");
    }

    public static void log(String pesan) {
        try (FileWriter fw = new FileWriter("log.txt", true)) {
            fw.write(LocalDateTime.now() + " - " + pesan + "\n");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
