import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

public class Practice07 {
    // T extends Comparable<T> - «T обязан уметь сравниваться»
    // compareTo возвращает число > 0, если первый больше второго
    static <T extends Comparable<T>> T max(T a, T b, T c) {
        T result = a;
        if (b.compareTo(result) > 0) result = b;
        if (c.compareTo(result) > 0) result = c;
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Кудрявский Никита Сергеевич, БОМ31ТВР, вариант 9");
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);

        // 1. Stack<String> - инвентарь из предметов
        System.out.print("Введите три предмета через пробел: ");
        String a = sc.next();
        String b = sc.next();
        String c = sc.next();

        Stack<String> inventory = new Stack<>();
        inventory.pushAll(List.of(a, b, c));
        System.out.println("\nИнвентарь: " + inventory + ", предметов: " + inventory.size());

        // 2. Утилита max на двух типах: String (по алфавиту) и Integer (по величине)
        System.out.println("max предметов (по алфавиту): " + max(a, b, c));
        System.out.println("max уровней (15, 42, 7): " + max(15, 42, 7));

        // 3. Pair через фабричный метод of
        Pair<String, Integer> weapon = Pair.of("Меч", 25);
        System.out.println("Пара: " + weapon + " — предмет " + weapon.getFirst() + ", урон " + weapon.getSecond());

        // 4. Второй тип-параметр + wildcard: Stack<Number> и List<Long>
        Stack<Number> coins = new Stack<>();
        coins.push(10000L);                   // 100 руб. в копейках (Long)
        List<Long> bonus = List.of(500L, 1000L); // 5 и 10 руб. в копейках
        coins.pushAll(bonus);                 // List<Long> подходит под List<? extends Number>
        coins.push(250L);                     // 2,50 руб. в копейках (Long)
        System.out.println("Монеты в копейках (Stack<Number>): " + coins);

        // 5. Достаём всё из инвентаря: последним положили - первым достали
        System.out.println("\nДостаём из инвентаря:");
        while (!inventory.isEmpty()) {
            System.out.println("  " + inventory.pop());
        }

        // 6. Пустой стек: pop бросает unchecked-исключение
        try {
            inventory.pop();
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
