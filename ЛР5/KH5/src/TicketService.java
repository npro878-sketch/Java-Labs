public class TicketService {
    private Ticket[] tickets;  // подготовленные билеты

    public TicketService(Ticket[] tickets) {
        this.tickets = tickets;
    }

    // Печатает все объекты, которые умеют печататься
    public void printAll(Printable[] items) {
        for (int i = 0; i < items.length; i++) {
            items[i].print();
        }
    }

    // Суммирует возврат по всем объектам, которые можно отменить
    public long totalRefund(Cancelable[] items) {
        long sum = 0;
        for (int i = 0; i < items.length; i++) {
            sum += items[i].refundAmount();
        }
        return sum;
    }

    // Сумма по билетам с переданным способом расчёта
    public long sum(Calculation calc) {
        long sum = 0;
        for (int i = 0; i < tickets.length; i++) {
            sum += calc.calculate(tickets[i]);
        }
        return sum;
    }

    // Печатает только те билеты, которые прошли отбор
    public void printSelected(Selection sel) {
        for (int i = 0; i < tickets.length; i++) {
            if (sel.test(tickets[i])) {
                System.out.println("  " + tickets[i].event + " — возврат " + (tickets[i].refundAmount() / 100.0) + " руб.");
            }
        }
    }

    // Отчёт без параметров
    public void printReport() {
        System.out.println("--- Отчёт по билетам ---");
        for (int i = 0; i < tickets.length; i++) {
            System.out.println((i + 1) + ". " + tickets[i].event + ": цена " + (tickets[i].price / 100.0)
                    + ", возврат " + (tickets[i].refundAmount() / 100.0));
        }
    }
}