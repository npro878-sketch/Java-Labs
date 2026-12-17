import java.util.Scanner;  // Scanner - чтение с клавиатуры

public class Practice04 {
    public static void main(String[] args) {
        System.out.println("Кудрявский Никита Сергеевич, БОМ31ТВР, вариант 9");

        // Срок подписки вводит пользователь - чтобы прогоны отличались
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите срок подписки (мес.): ");
        int months = sc.nextInt();

        // Массив базового типа Order, а внутри - объекты разных наследников.
        // Так можно, потому что Online, Store и Subscription - это тоже Order
        Order[] orders = {
                new Online("Анна", 150000L, "ул. Ленина, 10"), // 1500 руб = 150000 коп.
                new Store("Борис", 80000L, "A-123"),           // 800 руб = 80000 коп.
                new Subscription("Виктор", 30000L, months),    // 300 руб = 30000 коп.
                new Online("Галина", 230000L, "ул. Мира, 5"),  // 2300 руб = 230000 коп.
                new Store("Денис", 45000L, "B-777")            // 450 руб = 45000 коп.
        };

        // Полиморфизм: для каждого заказа вызываем describe(),
        // а Java сама выбирает нужную версию - по тому, какой это объект на самом деле
        System.out.println("\n=== Все заказы ===");
        for (int i = 0; i < orders.length; i++) {
            System.out.println((i + 1) + ". " + orders[i].info());
            System.out.println("   " + orders[i].describe());
        }

        System.out.println("\n=== Обработка подписок ===");
        processSubscriptions(orders);
    }

    // Отдельный метод: обрабатывает только подписки.
    // instanceof проверяет «это подписка?»; если да - сразу кладёт её в переменную s
    // (это и есть pattern matching: проверка + приведение типа в одном действии)
    static void processSubscriptions(Order[] orders) {
        for (Order o : orders) {
            if (o instanceof Subscription s) {
                long total = s.price * s.getPeriod();  // цена в копейках × число месяцев
                // Делим на 100.0 для вывода в рублях
                System.out.println("Подписка клиента " + s.customer + ": "
                        + s.getPeriod() + " мес. x " + (s.price / 100.0) + " руб. = " + (total / 100.0) + " руб.");
            }
        }
    }
}