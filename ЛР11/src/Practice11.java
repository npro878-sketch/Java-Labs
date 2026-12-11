public class Practice11 {
    public static void main(String[] args) throws Exception {
        System.out.println("kitchen#main#1 Кудрявский Никита Сергеевич, БОМ31ТВР, вариант 9");
        printFromThreads(System.out);

        int unsafe = OrderCounter.countUnsafe();
        // Гонка зависит от порядка работы потоков. Если повезло, пробуем ещё раз.
        for (int attempt = 1; unsafe == OrderCounter.EXPECTED && attempt < 10; attempt++) {
            unsafe = OrderCounter.countUnsafe();
        }
        System.out.println("kitchen#main#2 unsafe: " + unsafe);
        System.out.println("kitchen#main#3 synchronized: " + OrderCounter.countSynchronized());
        System.out.println("kitchen#main#4 AtomicInteger: " + OrderCounter.countAtomic());
        System.out.println("kitchen#main#5 Эталон счётчика: " + OrderCounter.EXPECTED);

        int parallel = MultiplesCounter.countInPool();
        int sequential = MultiplesCounter.countMultiples(1, MultiplesCounter.LIMIT);
        System.out.println("kitchen#main#6 Future.get(): " + parallel);
        System.out.println("kitchen#main#7 Однопоточный эталон: " + sequential);
        System.out.println("kitchen#main#8 Результаты совпали: " + (parallel == sequential));
        System.out.println("kitchen#main#9 Пул завершён");
    }

    static void printFromThreads(java.io.PrintStream output) throws InterruptedException {
        Thread first = new Thread(() -> printLines(output), "printer-0");
        Thread second = new Thread(() -> printLines(output), "printer-1");

        // Сначала запускаем оба потока, потом ждём завершения каждого.
        first.start();
        second.start();
        first.join();
        second.join();
    }

    private static void printLines(java.io.PrintStream output) {
        String name = Thread.currentThread().getName();
        for (int line = 1; line <= 20; line++) {
            output.println("kitchen#" + name + "#" + line);
            // Даём второму потоку возможность продолжить печать.
            Thread.yield();
        }
    }
}
