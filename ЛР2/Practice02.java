import java.util.Locale;   // Locale.US - дробные числа вводятся через точку (1.5)
import java.util.Scanner;  // Scanner - чтение данных с клавиатуры

public class Practice02 {
    // Один Scanner на всю программу; Locale.US - чтобы 1.5 читалось как число
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    // main только выводит меню и вызывает задачи - никаких вычислений здесь нет
    public static void main(String[] args) {
        System.out.println("Кудрявский Никита Сергеевич, БОМ31ТВР, вариант 9");

        int choice = -1;  // выбранный пункт меню (-1 - пока ничего не выбрано)
        while (choice != 0) { // крутим меню, пока пользователь не введёт 0
            System.out.println();
            System.out.println("1 - задача 64  (функция f(x))");
            System.out.println("2 - задача 81  (сумма квадратов от N до 2N)");
            System.out.println("3 - задача 121 (наименьшее K: 1+2+...+K >= N)");
            System.out.println("4 - задача 151 (номер последнего min/max)");
            System.out.println("5 - задача 181 (элементы с номерами K, 2K, 3K...)");
            System.out.println("6 - задача 221 (обмен массивов A и B)");
            System.out.println("0 - выход");
            System.out.print("Выбор: ");
            choice = sc.nextInt();

            switch (choice) {  // switch выбирает задачу по номеру пункта
                case 1 -> task64();
                case 2 -> task81();
                case 3 -> task121();
                case 4 -> task151();
                case 5 -> task181();
                case 6 -> task221();
                case 0 -> System.out.println("Выход.");
                default -> System.out.println("Нет такого пункта.");
            }
        }
    }

    // Задача 64: f(x) = 2*sin(x), если x > 0;  f(x) = 6 - x, если x <= 0
    static void task64() {
        System.out.print("Введите x: ");
        double x = sc.nextDouble(); // x вещественное -> тип double
        System.out.println("f(" + x + ") = " + f(x));
    }

    // Задача 81: сумма N^2 + (N+1)^2 + ... + (2N)^2, N > 0
    static void task81() {
        int n = readInt("Введите N (N > 0): ", 1, Integer.MAX_VALUE);
        System.out.println("Сумма = " + sumOfSquares(n, 2 * n));   // от N до 2N
    }

    // Задача 121: наименьшее K, при котором 1 + 2 + ... + K >= N, N > 1
    static void task121() {
        int n = readInt("Введите N (N > 1): ", 2, Integer.MAX_VALUE);
        int k = findK(n);
        System.out.println("K = " + k + ", сумма 1 + ... + K = " + sumTo(k));
    }

    // Задача 151: номер последнего экстремального (минимального или максимального) элемента
    static void task151() {
        int n = readInt("Введите N (N > 0): ", 1, Integer.MAX_VALUE);
        int[] a = readArray(n);
        System.out.println("Номер последнего экстремального элемента: " + lastExtremeNumber(a));
    }

    // Задача 181: вывести A[K], A[2K], A[3K], ... без условного оператора (if)
    // Поэтому проверки ввода сделаны циклом while внутри readInt, а не через if.
    static void task181() {
        int n = readInt("Введите N (N > 0): ", 1, Integer.MAX_VALUE);
        int[] a = readArray(n);
        int k = readInt("Введите K (1 <= K <= N): ", 1, n);
        System.out.print("Элементы с номерами, кратными " + k + ": ");
        printEveryK(a, k);
    }

    // Задача 221: поменять местами содержимое массивов A и B одинакового размера N
    static void task221() {
        int n = readInt("Введите N (N > 0): ", 1, Integer.MAX_VALUE);
        System.out.println("Массив A:");
        int[] a = readArray(n);
        System.out.println("Массив B:");
        int[] b = readArray(n);

        swapArrays(a, b); // меняем содержимое местами

        System.out.print("Новый A: ");
        printArray(a);
        System.out.print("Новый B: ");
        printArray(b);
    }

    // Функция из задачи 64. Math.sin принимает угол в радианах.
    static double f(double x) {
        if (x > 0) {
            return 2 * Math.sin(x);
        } else {  // сюда попадаем, когда x <= 0
            return 6 - x;
        }
    }

    // Сумма квадратов чисел от from до to включительно.
    // long - «длинное» целое: сумма квадратов быстро растёт и может не влезть в int
    static long sumOfSquares(int from, int to) {
        long sum = 0;
        for (int i = from; i <= to; i++) { // i пробегает from, from+1, ..., to
            sum += (long) i * i; // (long) - считаем квадрат уже в long, без переполнения
        }
        return sum;
    }

    // Наименьшее K, при котором 1 + 2 + ... + K >= n.
    // Цикл while: заранее неизвестно, сколько раз он выполнится.
    static int findK(int n) {
        int k = 0;
        long sum = 0;
        while (sum < n) {  // пока сумма ещё меньше N -
            k++;  // берём следующее число
            sum += k;  // и добавляем его к сумме
        }
        return k; // цикл остановился на первом K, где sum >= N
    }

    // Сумма 1 + 2 + ... + k (нужна, чтобы вывести саму сумму в задаче 121)
    static long sumTo(int k) {
        long sum = 0;
        for (int i = 1; i <= k; i++) {
            sum += i;
        }
        return sum;
    }

    // Номер (с 1, как в задачнике) последнего минимального или максимального элемента.
    static int lastExtremeNumber(int[] a) {
        int minIndex = 0;// индекс последнего минимума (индексы Java с 0)
        int maxIndex = 0; // индекс последнего максимума
        for (int i = 1; i < a.length; i++) {
            if (a[i] <= a[minIndex]) {// <= а не < : при равенстве запоминаем более поздний
                minIndex = i;
            }
            if (a[i] >= a[maxIndex]) { // то же самое для максимума
                maxIndex = i;
            }
        }
        // «Последний» экстремальный - тот, у которого индекс больше.
        // +1 переводит индекс Java (с 0) в номер из задачника (с 1).
        return Math.max(minIndex, maxIndex) + 1;
    }

    // Выводит элементы с номерами K, 2K, 3K, ... без if.
    // Номер i из задачника (с 1) -> индекс a[i - 1] в Java.
    static void printEveryK(int[] a, int k) {
        for (int i = k; i <= a.length; i += k) {   // i = K, 2K, 3K, ... пока не выйдем за N
            System.out.print(a[i - 1] + " ");
        }
        System.out.println();
    }

    // Меняет местами содержимое массивов a и b поэлементно.
    // Меняются сами элементы, поэтому изменения видны и в task221.
    static void swapArrays(int[] a, int[] b) {
        for (int i = 0; i < a.length; i++) {
            int temp = a[i]; // temp - временная переменная, чтобы не потерять a[i]
            a[i] = b[i];
            b[i] = temp;
        }
    }

    // Формирование массива: создаём массив из n элементов и заполняем его с клавиатуры
    static int[] readArray(int n) {
        int[] a = new int[n];                  // new int[n] - новый массив из n нулей
        System.out.print("Введите " + n + " элемент(ов) через пробел: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        return a;
    }

    // перегрузка: два метода printArray с одинаковым именем, но разными параметрами.
    // Java сама выбирает нужный по тому, сколько аргументов передали.

    // Вариант 1: вывести весь массив
    static void printArray(int[] a) {
        printArray(a, 1, a.length);            // весь массив = элементы с 1-го по последний
    }

    // Вариант 2: вывести элементы с номерами from..to (номера с 1, как в задачнике)
    static void printArray(int[] a, int from, int to) {
        for (int i = from; i <= to; i++) {
            System.out.print(a[i - 1] + " ");  // номер i -> индекс i - 1
        }
        System.out.println();
    }

    // Читает целое число от min до max. Пока число вне диапазона - просит ввести снова.
    // Проверка сделана циклом while, поэтому if для неё не нужен (это важно для задачи 181).
    static int readInt(String prompt, int min, int max) {
        System.out.print(prompt);
        int x = sc.nextInt();
        while (x < min || x > max) {           // || - «или»: меньше min или больше max
            System.out.print("Неверное значение, ещё раз: ");
            x = sc.nextInt();
        }
        return x;
    }
}
