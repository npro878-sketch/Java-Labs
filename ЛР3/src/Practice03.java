import java.util.ArrayList;
import java.util.Scanner;

public class Practice03 {
    public static void main(String[] args) {
        System.out.println("Кудрявский Никита Сергеевич, БОМ31ТВР, вариант 9");
        System.out.println();

        // 1. Создаём хранилище и добавляем 5 блюд (по условию нужно не меньше 4)
        DishStorage storage = new DishStorage();
        // Цены передаем в копейках: 250 руб -> 25000 коп.
        storage.add(new Dish("Борщ", "Супы", 25000L, 300));
        storage.add(new Dish("Солянка", "Супы", 29000L, 300));
        storage.add(new Dish("Цезарь", "Салаты", 32000L, 220));
        storage.add(new Dish("Чизкейк", "Десерты", 21000L, 150));
        storage.add(new Dish("Плов", "Горячее", 34000L, 350));

        System.out.println("=== Все блюда ===");
        storage.printAll();

        // 2. Поиск по категории - категорию вводит пользователь
        Scanner sc = new Scanner(System.in);
        System.out.print("\nВведите категорию для поиска: ");
        String category = sc.nextLine();                 // nextLine читает всю строку целиком

        ArrayList<Dish> found = storage.findByCategory(category);
        if (found.isEmpty()) {
            System.out.println("Блюд в категории \"" + category + "\" нет");
        } else {
            System.out.println("Найдено: " + found.size());
            for (Dish d : found) {
                System.out.println("  " + d);            // println сам вызывает d.toString()
            }
        }

        // 3. equals и hashCode: два разных объекта с одинаковыми данными
        System.out.println("\n=== equals и hashCode ===");
        Dish a = new Dish("Борщ", "Супы", 25000L, 300);
        Dish b = new Dish("Борщ", "Супы", 25000L, 300);
        System.out.println("a == b:      " + (a == b));       // false: это два разных объекта в памяти
        System.out.println("a.equals(b): " + a.equals(b));    // true: данные совпадают
        System.out.println("hashCode a = " + a.hashCode() + ", b = " + b.hashCode());

        // 4. Удаление: удаляем «Борщ» с помощью другого объекта с теми же данными.
        //    Это работает только благодаря equals
        System.out.println("\n=== Удаление ===");
        System.out.println("Удалить " + b + ": " + storage.remove(b));
        System.out.println("Удалить ещё раз: " + storage.remove(b));  // уже нет - false
        storage.printAll();

        // 5. Проверка в конструкторе: пробуем создать блюдо с пустым названием.
        //    try - «попробуй», catch - «если вылетело исключение, обработай его здесь»
        System.out.println("\n=== Проверка в конструкторе ===");
        try {
            new Dish("", "Супы", 10000L, 200);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());  // getMessage - текст из throw
        }
    }
}