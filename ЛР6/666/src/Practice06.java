import java.util.Scanner;                      // чтение с клавиатуры

public class Practice06 {
    static boolean debug = false;  // режим отладки: печатать ли полный stack trace

    public static void main(String[] args) {
        System.out.println("Кудрявский Никита Сергеевич, БОМ31ТВР, вариант 9");
        Scanner sc = new Scanner(System.in);

        // Консольное меню: крутится, пока не введут exit
        while (true) {
            System.out.print("\nКоманда (newOrder, parseTable, debug, exit): ");
            String command = sc.nextLine().trim();  // trim() убирает лишние пробелы по краям

            // try - пробуем выполнить команду. Любая ошибка ловится ниже и не роняет программу
            try {
                switch (command) {
                    case "newOrder" -> {
                        System.out.print("Номер стола: ");
                        int table = parseNumber(sc.nextLine());
                        System.out.print("Сколько позиций: ");
                        int items = parseNumber(sc.nextLine());
                        Order order = new Order(table, items);   // тут может вылететь EmptyOrderException
                        System.out.println("Заказ создан: " + order);
                        FileLogger.writeLog("Создан заказ: " + order);
                    }
                    case "parseTable" -> {
                        System.out.print("Введите номер стола: ");
                        int table = parseNumber(sc.nextLine());  // тут может вылететь IllegalArgumentException
                        System.out.println("Стол номер " + table + " — формат верный");
                        FileLogger.writeLog("Разобран номер стола: " + table);
                    }
                    case "debug" -> {
                        debug = !debug;  // ! - «наоборот»: был выключен - включится, и наоборот
                        System.out.println("Режим debug: " + (debug ? "включён" : "выключен"));
                    }
                    case "exit" -> {
                        System.out.println("Выход.");
                        return;  // выходим из main - программа завершается
                    }
                    default -> System.out.println("Нет такой команды");
                }
            } catch (EmptyOrderException e) {
                System.out.println("Ошибка заказа: " + e.getMessage());
                if (debug) e.printStackTrace();  // в режиме debug - полный путь ошибки
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка ввода: " + e.getMessage());
                if (debug) e.printStackTrace();
            }
        }
    }

    // Метод разбора: превращает текст в целое число.
    // Если в тексте не число - бросаем IllegalArgumentException,
    // а исходную ошибку кладём внутрь как причину (cause)
    static int parseNumber(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("«" + text + "» — не число", e);  // e - причина (cause)
        }
    }
}