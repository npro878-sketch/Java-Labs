import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

final class FileUtils {
    // Методы статические, поэтому объект FileUtils создавать не нужно.
    private FileUtils() {
    }

    static void copy(Path source, Path destination) throws IOException {

        if (Files.notExists(source)) { //проверяет, что исходника нет
            throw new NoSuchFileException(source.toString()); //Если его нет прерывает метод и сообщает, какой файл отсутствует
        }

        Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING); //Cоздаёт копию. REPLACE_EXISTING разрешает заменить urls-copy.txt, если запустить программу повторно
    }

    static void printStatistics(Path input) throws IOException {

        String text = Files.readString(input, StandardCharsets.UTF_8); //читает весь urls.txt
        String trimmed = text.strip(); //убирает пробельные символы по краям. Получается отдельная строка trimmed для подсчёта слов.

        int words = trimmed.isEmpty() ? 0 : trimmed.split("(?U)\\s+").length; //если 0 слов, то split делит текст по одному символу, а .length делит текст по нескольким пробельным символам
        long lines = text.lines().count(); //считает строки исходного текста
        // В число символов входят пробелы и переводы строк.
        int characters = text.codePointCount(0, text.length()); //считает символы исходного текста, включая пробелы и переводы строк. В text все сохр
        System.out.println("Строк: " + lines + ", слов: " + words + ", символов: " + characters);
    }

    static int filterHttps(Path input, Path output) throws IOException {
        List<String> matches = new ArrayList<>();
        for (String line : Files.readAllLines(input, StandardCharsets.UTF_8)) {
            // Префикс должен стоять с первого символа и совпадать по регистру.
            if (line.startsWith("https://")) { //Строка начинается именно с https://?
                matches.add(line);
            }
        }

        Files.write(output, matches, StandardCharsets.UTF_8); //записывает весь список в output.txt
        return matches.size(); //возврат записанных срок
    }

    static List<String> listTxt(Path directory) throws IOException {
        List<String> names = new ArrayList<>();
        // Просматриваем только эту папку. После цикла Java закроет список файлов.
        try (DirectoryStream<Path> entries = Files.newDirectoryStream(directory, "*.txt")) {
            for (Path entry : entries) {
                // Папка с именем вроде notes.txt в результат не попадёт.
                if (Files.isRegularFile(entry) && entry.getFileName().toString().endsWith(".txt")) {
                    names.add(entry.getFileName().toString());
                }
            }
        }
        // Сортируем имена, чтобы порядок вывода был предсказуемым.
        names.sort(null);
        return names;
    }
}
//У моего urls.txt получается 10 строк, 10 слов, 238 символов