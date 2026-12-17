public class Subscription extends Order {
    private int period;  // дополнительное поле: срок подписки в месяцах

    public Subscription(String customer, long price, int period) {
        super(customer, price);
        this.period = period;
    }

    // Геттер: поле private, а метод processSubscriptions должен узнать срок
    public int getPeriod() {
        return period;
    }

    @Override
    public String describe() {
        // Делим на 100.0 для вывода в рублях
        return "Подписка на " + period + " мес. (" + (price / 100.0) + " руб. в месяц)";
    }
}