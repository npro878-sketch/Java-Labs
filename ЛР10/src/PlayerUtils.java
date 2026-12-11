import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

final class PlayerUtils {
    private PlayerUtils() {
    }

    static List<Player> readPlayers(Path file) throws IOException {
        // Files.lines даёт поток строк. После чтения try сам закрывает файл.
        try (Stream<String> lines = Files.lines(file, StandardCharsets.UTF_8)) { //даёт поток строк из файла
            return lines.filter(line -> !line.isBlank()) //пропускает только строки, в которых есть текст
                    .map(PlayerUtils::parsePlayer) //запускается для каждой оставшейся строки. split(";") делит на имя, команду и голы, а Integer.parseInt(...) превращает "12" в число 12. Затем new Player(...) сохраняет эти три значения в одном объекте
                    .toList(); //собирает все готовое в список
        }
    }

    private static Player parsePlayer(String line) {
        // В файле порядок такой: имя, команда, голы.
        String[] parts = line.split(";");
        return new Player(parts[0], parts[1], Integer.parseInt(parts[2]));
    }

    //КОНВЕЕРЫ (2 шт, третий в мэйне)

    static List<String> namesWithAtLeastTenGoals(List<Player> players) {
        // ПЕРВЫЙ КОНВЕЕР отбор, имена, сортировка
        return players.stream()
                .filter(player -> player.getGoals() >= 10) //решает, кого оставить
                .map(Player::getName)  //превращает каждого прошедшего игрока в его имя
                .sorted() //сортирует уже имена
                .toList(); //собирает
    }

    static int totalGoals(List<Player> players) {
        // ВТОРОЙ КОНВЕЕР общая сумма
        return players.stream().mapToInt(Player::getGoals).sum(); //берёт число голов каждого игрока и складывает их
    }

    static Map<String, List<Player>> groupByTeam(List<Player> players) {
        // спрашивает у каждого игрока его команду и кладёт его в соответствующую группу
        return players.stream().collect(Collectors.groupingBy(Player::getTeam));
    }

    static Optional<Player> findBest(List<Player> players) {
        // max выбирает игрока с наибольшим числом голов. Пустой поток даёт Optional.empty().
        return players.stream().max(Comparator.comparingInt(Player::getGoals));
    }
}

//	Читает файл, отбирает игроков, считает сумму, группирует и ищет лучшего
// List хранит данные/ Stream позволяет выполнить над ними цепочку действий