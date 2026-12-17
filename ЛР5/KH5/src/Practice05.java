import java.util.Scanner;

public class Practice05 {
    public static void main(String[] args) {
        System.out.println("Кудрявский Никита Сергеевич, БОМ31ТВР, вариант 9");

        // 1. Три билета - по одному каждого наследника (цены в копейках)
        Cinema cinema = new Cinema("Дюна", 45000L);
        Concert concert = new Concert("Рок-фестиваль", 300000L);
        Train train = new Train("Хабаровск — Владивосток", 250000L);

        // Одни и те же билеты в трёх массивах разного типа
        Ticket[] tickets = {cinema, concert, train};
        Printable[] printables = {cinema, concert, train};
        Cancelable[] cancelables = {cinema, concert, train};

        TicketService service = new TicketService(tickets);

        // 2. Сервис работает с массивами интерфейсных типов
        System.out.println("\n=== Все билеты (Printable) ===");
        service.printAll(printables);
        System.out.println("Общий возврат (Cancelable): " + (service.totalRefund(cancelables) / 100.0) + " руб.");

        // 3. default-метод cancel() из интерфейса Cancelable
        System.out.println("\n=== default-метод cancel() ===");
        cinema.cancel();

        // 4. Calculation двумя способами
        System.out.println("\n=== Calculation: анонимный класс и лямбда ===");

        Calculation anon = new Calculation() {
            @Override
            public long calculate(Ticket ticket) {
                return ticket.refundAmount();
            }
        };

        Calculation lambda = ticket -> ticket.refundAmount();

        long sum1 = service.sum(anon);
        long sum2 = service.sum(lambda);
        System.out.println("Сумма (анонимный класс): " + (sum1 / 100.0));
        System.out.println("Сумма (лямбда):          " + (sum2 / 100.0));
        System.out.println("Совпадают: " + (sum1 == sum2));

        // 5. Selection: отбор по двум порогам
        Scanner sc = new Scanner(System.in);
        System.out.print("\nВведите первый порог возврата (в рублях): ");
        long limit1 = (long) (sc.nextDouble() * 100); // перевод в копейки
        System.out.print("Введите второй порог возврата (в рублях): ");
        long limit2 = (long) (sc.nextDouble() * 100); // перевод в копейки

        Selection above1 = ticket -> ticket.refundAmount() > limit1;
        Selection above2 = ticket -> ticket.refundAmount() > limit2;

        System.out.println("Возврат больше " + (limit1 / 100.0) + ":");
        service.printSelected(above1);
        System.out.println("Возврат больше " + (limit2 / 100.0) + ":");
        service.printSelected(above2);

        // 6. Ссылка на метод printReport, положенная в Runnable
        System.out.println();
        Runnable report = service::printReport;
        report.run();
    }
}