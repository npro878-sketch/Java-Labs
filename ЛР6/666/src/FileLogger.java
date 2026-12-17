import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileLogger {
    // Дописывает строку в конец файла log.txt (UTF-8).
    public static void writeLog(String line) {
        try {
            // CREATE - создать файл, если его нет; APPEND - дописывать в конец, а не затирать
            Files.writeString(Path.of("log.txt"), line + System.lineSeparator(),
                    StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Не удалось записать в log.txt: " + e.getMessage());
        }
    }
}