import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Practice11Test {
    // Проверяем все метки. Порядок между потоками может меняться.
    @Test
    void printsTwentyLinesPerThread() throws InterruptedException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            Practice11.printFromThreads(output);
        }
        List<String> lines = buffer.toString(StandardCharsets.UTF_8).lines().toList();
        assertEquals(40, lines.size());
        assertEquals(40, new HashSet<>(lines).size());
        for (int line = 1; line <= 20; line++) {
            assertTrue(lines.contains("kitchen#printer-0#" + line));
            assertTrue(lines.contains("kitchen#printer-1#" + line));
        }
    }

    @Test
    void synchronizedCounterKeepsAllOrders() throws InterruptedException {
        assertEquals(400_000, OrderCounter.countSynchronized());
    }

    @Test
    void atomicCounterKeepsAllOrders() throws InterruptedException {
        assertEquals(400_000, OrderCounter.countAtomic());
    }

    // Для unsafe точного ответа нет, поэтому тестируем стабильные версии и пул.
    @Test
    void poolMatchesSequentialCount() throws Exception {
        assertEquals(3, MultiplesCounter.countMultiples(3, 9));
        assertEquals(15_000, MultiplesCounter.countMultiples(1, MultiplesCounter.LIMIT));
        assertEquals(15_000, MultiplesCounter.countInPool());
    }
}
