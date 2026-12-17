import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

class Practice08Test {
    @TempDir
    Path directory;

    @Test
    void readsValidPlayersAndSkipsInvalidLines() throws IOException {
        Path file = directory.resolve("players.txt");
        Files.writeString(file, " Иванов ; Тигры ; 12 ; 9\n\n"
                + "Игрок;Волки;abc;5\nИгрок;Волки;4\nПетров;Волки;8;10\n");

        List<Player> players = PlayerUtils.readPlayers(file.toString());

        assertEquals(2, players.size());
        Player first = players.get(0);
        assertEquals("Иванов", first.getName());
        assertEquals("Тигры", first.getTeam());
        assertEquals(12, first.getGoals());
        assertEquals(9, first.getNumber());
        assertEquals("Петров", players.get(1).getName());
    }

    @Test
    void missingFileReturnsEmptyList() {
        assertTrue(PlayerUtils.readPlayers(directory.resolve("missing.txt").toString()).isEmpty());
    }

    @Test
    void filterUsesStrictThresholdAndPreservesOrder() {
        Player first = new Player("А", "Тигры", 12, 9);
        Player boundary = new Player("Б", "Волки", 10, 10);
        Player last = new Player("В", "Орлы", 14, 11);

        assertEquals(List.of(first, last),
                PlayerUtils.filter(List.of(first, boundary, last), player -> player.getGoals() > 10));
    }

    @Test
    void sumUsesProvidedCalculationAndHandlesEmptyList() {
        assertEquals(20.0, PlayerUtils.sum(List.of(
                new Player("А", "Тигры", 12, 9),
                new Player("Б", "Волки", 8, 10)), Player::getGoals));
        assertEquals(1.5, PlayerUtils.sum(List.of(0.5, 1.0), value -> value));
        assertEquals(0.0, PlayerUtils.sum(List.<Player>of(), Player::getGoals));
    }
}
