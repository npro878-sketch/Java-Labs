import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

final class MultiplesCounter {
    static final int LIMIT = 45_000;
    private static final int SEGMENTS = 3;

    static int countInPool() throws InterruptedException, ExecutionException {
        List<Future<Integer>> results = new ArrayList<>();
        int total = 0;

        // Три задачи отправляем в фиксированный пул из трёх потоков.
        // При выходе из try пул закрывается и ждёт завершения своих задач.
        try (ExecutorService pool = Executors.newFixedThreadPool(3)) {
            for (int i = 0; i < SEGMENTS; i++) {
                int start = i * LIMIT / SEGMENTS + 1;
                int end = (i + 1) * LIMIT / SEGMENTS;
                Callable<Integer> task = () -> countMultiples(start, end);
                results.add(pool.submit(task));
            }

            // get ждёт ответ задачи. Складываем ответы в главном потоке.
            for (Future<Integer> result : results) {
                total += result.get();
            }
        }
        return total;
    }

    static int countMultiples(int start, int end) {
        int count = 0;
        for (int number = start; number <= end; number++) {
            if (number % 3 == 0) {
                count++;
            }
        }
        return count;
    }
}
