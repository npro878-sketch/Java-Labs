import java.util.Arrays;   // Arrays.toString() - чтобы красиво вывести массив аргументов
import java.util.Locale;   // Locale.US - чтобы дробные числа вводились через точку (2.5)
import java.util.Scanner;  // Scanner - чтение данных с клавиатуры

public class Hello {
    static Scanner in = new Scanner(System.in).useLocale(Locale.US); // объект для ввода с клавиатуры
    static String[] data = {};  // сюда попадут аргументы командной строки (по умолчанию пусто)
    static int pos = 0;   // номер аргумента, который возьмём следующим

    public static void main(String[] args) {
        System.out.println("ФИО: Кудрявский Никита Сергеевич");
        System.out.println("Группа: БОМ31ТВР");
        System.out.println("Вариант: 9");

        if (args.length > 0) {  // программу запустили с аргументами
            System.out.println("Аргументы: " + Arrays.toString(args));
            data = args; // запоминаем аргументы
            pos = 1; // args[0] - номер задачи, данные идут с args[1]
            runTask(args[0]); // выполняем нужную задачу
            return; // и завершаем программу
        }

        while (true) {  // бесконечный цикл меню, выходим по 0
            System.out.println("\n1 - задача 11 | 2 - задача 27 | 3 - задача 51 | 4 - задача 59 | 0 - выход");
            System.out.print("Выбор: ");
            String choice = in.next(); // читаем выбранный пункт
            if (choice.equals("0")) break; // break - выход из цикла
            runTask(choice);
        }
    }

    // Запускает задачу по пункту меню (1–4) или по номеру из задачника (11, 27, 51, 59)
    static void runTask(String n) {
        switch (n) {
            case "1", "11" -> task11();
            case "2", "27" -> task27();
            case "3", "51" -> task51();
            case "4", "59" -> task59();
            default -> System.out.println("Нет такой задачи");
        }
    }

    // Задача 11: сумма, разность, произведение и частное модулей двух ненулевых чисел
    static void task11() {
        double a = readDouble("Первое число: ");
        double b = readDouble("Второе число: ");
        if (a == 0 || b == 0) {  // || означает «или»
            System.out.println("Ошибка: числа не должны быть равны 0");
            return;  // выходим из метода, дальше не считаем
        }
        a = Math.abs(a); // Math.abs - модуль числа
        b = Math.abs(b);
        System.out.println("Сумма модулей: " + (a + b));
        System.out.println("Разность модулей: " + (a - b));
        System.out.println("Произведение модулей: " + (a * b));
        System.out.println("Частное модулей: " + (a / b));
    }

    // Задача 27: A^8 через вспомогательную переменную и три умножения
    static void task27() {
        double a = readDouble("Число A: ");
        double p = a * a; // p - вспомогательная переменная, 1-е умножение: A^2
        System.out.println("A^2 = " + p);
        p = p * p;   // 2-е умножение: A^2 * A^2 = A^4
        System.out.println("A^4 = " + p);
        p = p * p;   // 3-е умножение: A^4 * A^4 = A^8
        System.out.println("A^8 = " + p);
    }

    // Задача 51: если A != B - обеим присвоить большее, иначе обеим присвоить 0
    static void task51() {
        int a = readInt("A: ");
        int b = readInt("B: ");
        if (a != b) {  // != означает «не равно»
            int max = Math.max(a, b);  // Math.max - большее из двух чисел
            a = max;
            b = max;
        } else {
            a = 0;
            b = 0;
        }
        System.out.println("A = " + a + ", B = " + b);
    }

    // Задача 59: какая из точек B и C ближе к A на числовой оси
    static void task59() {
        double a = readDouble("Точка A: ");
        double b = readDouble("Точка B: ");
        double c = readDouble("Точка C: ");
        double distB = Math.abs(b - a); // расстояние на оси = модуль разности координат
        double distC = Math.abs(c - a);
        if (distB < distC) {
            System.out.println("Ближе точка B, расстояние: " + distB);
        } else if (distC < distB) {
            System.out.println("Ближе точка C, расстояние: " + distC);
        } else {
            System.out.println("B и C на одинаковом расстоянии: " + distB);
        }
    }

    // Читает дробное число: сначала из аргументов, а если их нет - с клавиатуры
    static double readDouble(String prompt) {
        System.out.print(prompt);
        if (pos < data.length) { // остались ещё аргументы?
            System.out.println(data[pos]);// показываем, какое значение взяли
            return Double.parseDouble(data[pos++]); // строка -> число; pos++ сдвигает к следующему
        }
        while (!in.hasNextDouble()) {  // пока введено не число...
            in.next();  // ...выбрасываем неверный ввод
            System.out.print("Это не число, ещё раз: ");
        }
        return in.nextDouble();
    }

    // То же самое, но для целых чисел
    static int readInt(String prompt) {
        System.out.print(prompt);
        if (pos < data.length) {
            System.out.println(data[pos]);
            return Integer.parseInt(data[pos++]);
        }
        while (!in.hasNextInt()) {
            in.next();
            System.out.print("Это не целое число, ещё раз: ");
        }
        return in.nextInt();
    }
}
