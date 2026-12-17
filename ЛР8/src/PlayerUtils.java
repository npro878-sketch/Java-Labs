import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

final class PlayerUtils {
    private PlayerUtils() {
    }

    // В каждой записи четыре поля: имя, команда, голы и номер.
    // О неверной записи сообщаем и переходим к следующей.
    static List<Player> readPlayers(String fileName) {
        List<Player> list = new ArrayList<>();
        List<String> lines;
        try {
            lines = Files.readAllLines(Path.of(fileName), StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл " + fileName + ": " + e.getMessage());
            return list;
        }

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split(";", -1);  // -1 сохраняет пустое последнее поле, чтобы его можно было проверить.
            if (parts.length != 4) {
                System.out.println("Строка " + (i + 1) + " пропущена: нужно 4 поля, а их " + parts.length + " -> " + line);
                continue;
            }
            if (parts[0].isBlank() || parts[1].isBlank()) {
                System.out.println("Строка " + (i + 1) + " пропущена: имя и команда обязательны -> " + line);
                continue;
            }
            try {
                int goals = Integer.parseInt(parts[2].trim());
                int number = Integer.parseInt(parts[3].trim());
                list.add(new Player(parts[0].trim(), parts[1].trim(), goals, number));
            } catch (NumberFormatException e) {
                System.out.println("Строка " + (i + 1) + " пропущена: голы и номер должны быть числами -> " + line);
            }
        }
        return list;
    }

    // Оставляем только игроков, которые проходят проверку.
    static List<Player> filter(List<Player> players, Predicate<Player> condition) {
        List<Player> result = new ArrayList<>();
        for (Player p : players) {
            if (condition.test(p)) {
                result.add(p);
            }
        }
        return result;
    }

    // Берём число из каждого элемента через calculate и складываем.
    // Если список пуст, сумма останется нулевой.
    static <T> double sum(List<T> values, Calculation<T> calculation) {
        double total = 0;
        for (T value : values) {
            total += calculation.calculate(value);
        }
        return total;
    }

    // Из общего проекта берём файл ЛР8, из проекта ЛР8 — файл в текущей папке.
    static List<Player> readPlayers() {
        Path lab = Path.of("ЛР8");
        Path file = Files.isDirectory(lab) ? lab.resolve("players.txt") : Path.of("players.txt");
        return readPlayers(file.toString());
    }
}
