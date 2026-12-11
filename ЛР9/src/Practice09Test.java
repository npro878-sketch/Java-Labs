import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class Practice09Test {
    // Для каждого теста JUnit создаёт отдельную временную папку.
    @TempDir
    Path directory;
    //сравнивает байты исходника и копии, а затем проверяет исключение для отсутствующего файла
    @Test
    void copiesFileAndChecksMissingSource() throws IOException {
        Path input = Files.writeString(directory.resolve("urls.txt"), "https://пример.рф");
        Path copy = Files.writeString(directory.resolve("copy.txt"), "старое");
        FileUtils.copy(input, copy);
        // Копия должна совпасть с исходником байт в байт.
        assertArrayEquals(Files.readAllBytes(input), Files.readAllBytes(copy));
        assertThrows(NoSuchFileException.class,
                () -> FileUtils.copy(directory.resolve("missing.txt"), copy));
    }
//сравнивает текст в консоли с ожидаемыми числами для обычного и пустого файла
    @Test
    void countsLinesWordsAndCharacters() throws IOException {
        Path input = Files.writeString(directory.resolve("urls.txt"), "кот дом\nмир\n");
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        // Перехватываем вывод, чтобы сравнить его с ожидаемой статистикой.
        PrintStream original = System.out;
        try (PrintStream capture = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);
            FileUtils.printStatistics(input);
            FileUtils.printStatistics(Files.createFile(directory.resolve("empty.txt")));
        } finally {
            // Возвращаем обычный вывод, даже если проверка прервётся.
            System.setOut(original);
        }
        assertEquals(List.of("Строк: 2, слов: 3, символов: 12",
                "Строк: 0, слов: 0, символов: 0"),
                buffer.toString(StandardCharsets.UTF_8).lines().toList());
    }
//проверяет точный префикс и то, что старый результат исчезает при прогоне без совпадений
    @Test
    void keepsOnlyExactHttpsPrefixAndClearsOldOutput() throws IOException {
        Path input = Files.write(directory.resolve("urls.txt"), List.of(
                "https://пример.рф", "http://example.org", " https://example.org",
                "HTTPS://example.org", "https://example.org"));
        Path output = directory.resolve("output.txt");
        assertEquals(2, FileUtils.filterHttps(input, output));
        assertEquals(List.of("https://пример.рф", "https://example.org"), Files.readAllLines(output));

        // После прогона без совпадений старые строки должны исчезнуть.
        Files.writeString(input, "http://example.org");
        assertEquals(0, FileUtils.filterHttps(input, output));
        assertEquals(0, Files.size(output));
    }
//проверяет, что в список попадают только .txt-файлы текущей папки и что имена отсортированы
    @Test
    void listsOnlyTxtFilesInCurrentDirectory() throws IOException {
        Files.createFile(directory.resolve("b.txt"));
        Files.createFile(directory.resolve("a.txt"));
        Files.createFile(directory.resolve("notes.log"));
        // Даже если имя папки заканчивается на .txt, внутрь заходить не нужно.
        Path nested = Files.createDirectory(directory.resolve("nested.txt"));
        Files.createFile(nested.resolve("hidden.txt"));
        assertEquals(List.of("a.txt", "b.txt"), FileUtils.listTxt(directory));
    }
}
