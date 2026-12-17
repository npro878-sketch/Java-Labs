public abstract class Ticket {
    protected String event;  // название
    protected long price;    // цена

    public Ticket(String event, long price) {
        this.event = event;
        this.price = price;
    }

    // Абстрактный метод: только объявлен, кода нет.
    // Каждый наследник обязан написать свою формулу
    public abstract long refundAmount();
}