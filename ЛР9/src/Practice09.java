import java.io.IOException;
import java.nio.file.Path;

public class Practice09 {
    public static void main(String[] args) {
        // На этом этапе программа запомнила, где искать файл.resolve добавляет имя файла к пути.
        Path directory = Path.of("data", "v09"); //склеивает части пути
        Path input = directory.resolve("urls.txt");//дописывает имя файла к папке

        try {
            // Сначала сохраняем полную копию, потом считаем статистику исходника.
            FileUtils.copy(input, directory.resolve("urls-copy.txt"));
            FileUtils.printStatistics(input);
            // После подсчёта записываем только подходящие строки в отдельный файл.
            int matches = FileUtils.filterHttps(input, directory.resolve("output.txt")); //Метод получает путь к исходнику и к результату. создаёт пустой matches и читает исходник по одной строке в цикле
            System.out.println("Строк записано в output.txt: " + matches);
            // Смотрим папку последней, чтобы в список попали и созданные файлы.
            System.out.println("Файлы .txt: " + FileUtils.listTxt(directory));
        // Ошибку чтения или записи показываем в консоли.
        } catch (IOException e) {
            System.err.println("Ошибка работы с файлами: " + e.getMessage());
        }
    }
}

//FileUtils — класс с методами для работы с файлами