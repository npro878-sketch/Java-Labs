import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

final class OrderCounter {
    private static final int THREADS = 4;
    private static final int ITERATIONS = 100_000;
    static final int EXPECTED = THREADS * ITERATIONS;

    private int orders;
    private final AtomicInteger atomicOrders = new AtomicInteger();

    static int countUnsafe() throws InterruptedException {
        OrderCounter counter = new OrderCounter();
        // Два потока могут прочитать одно значение и потерять одно прибавление.
        runWorkers(() -> counter.orders++);
        return counter.orders;
    }

    static int countSynchronized() throws InterruptedException {
        OrderCounter counter = new OrderCounter();
        runWorkers(counter::addOrder);
        return counter.orders;
    }

    private synchronized void addOrder() {
        // Один поток за раз меняет поле orders у этого объекта.
        orders++;
    }

    static int countAtomic() throws InterruptedException {
        OrderCounter counter = new OrderCounter();
        runWorkers(counter.atomicOrders::incrementAndGet);
        return counter.atomicOrders.get();
    }

    private static void runWorkers(Runnable increment) throws InterruptedException {
        Thread[] workers = new Thread[THREADS];
        CountDownLatch start = new CountDownLatch(1);
        for (int i = 0; i < workers.length; i++) {
            workers[i] = new Thread(() -> {
                try {
                    start.await();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                for (int j = 0; j < ITERATIONS; j++) {
                    increment.run();
                }
            }, "counter-" + i);
            workers[i].start();
        }

        // Открываем общий старт только после запуска всех потоков.
        start.countDown();
        for (Thread worker : workers) {
            worker.join();
        }
    }
}
