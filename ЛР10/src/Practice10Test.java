import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class Practice10Test {
    @TempDir
    Path directory;

    private final Player anna = new Player("Анна", "Тигры", 12);
    private final Player boris = new Player("Борис", "Волки", 10);
    private final Player vera = new Player("Вера", "Тигры", 9);
    private final List<Player> players = List.of(boris, vera, anna);

    // Проверяем чтение русских букв, трёх полей и пропуск пустой строки.
    @Test
    void readsPlayersFromFile() throws IOException {
        Path file = Files.writeString(directory.resolve("players.txt"), "Анна;Тигры;12\n\nБорис;Волки;10\n");
        List<Player> result = PlayerUtils.readPlayers(file);
        assertEquals(2, result.size());
        assertEquals("Анна", result.get(0).getName());
        assertEquals("Тигры", result.get(0).getTeam());
        assertEquals(12, result.get(0).getGoals());
    }

    // Ровно 10 голов проходит. Имена сортируются, сумма считается по всем игрокам.
    @Test
    void filtersSortsAndSums() {
        assertEquals(List.of("Анна", "Борис"), PlayerUtils.namesWithAtLeastTenGoals(players));
        assertEquals(31, PlayerUtils.totalGoals(players));
        assertEquals(0, PlayerUtils.totalGoals(List.of()));
    }

    @Test
    void groupsPlayersByTeam() {
        var groups = PlayerUtils.groupByTeam(players);
        assertEquals(2, groups.size());
        assertEquals(List.of(vera, anna), groups.get("Тигры"));
        assertEquals(List.of(boris), groups.get("Волки"));
    }

    // Проверяем, что оба способа показывают одного игрока и обрабатывают пустой список.
    @Test
    void showsBothOptionalResults() {
        assertSame(anna, PlayerUtils.findBest(players).orElseThrow());
        assertTrue(PlayerUtils.findBest(List.of()).isEmpty());

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream capture = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);
            Practice10.showBest(PlayerUtils.findBest(players));
            Practice10.showBest(PlayerUtils.findBest(List.of()));
        } finally {
            System.setOut(original);
        }

        assertEquals(List.of(
                "Строка отчёта: Анна: 12 голов",
                "Объект: Анна, голов: 12",
                "Строка отчёта: Нет данных",
                "NoSuchElementException: Нет данных для выбора лучшего игрока"),
                buffer.toString(StandardCharsets.UTF_8).lines().toList());
    }
}
