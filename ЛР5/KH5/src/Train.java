public class Train extends Ticket implements Printable, Cancelable {
    public Train(String event, long price) {
        super(event, price);
    }

    @Override
    public long refundAmount() {
        return price - 20000L; // Возврат всё, кроме сбора 200 руб. (20000 коп.)
    }

    @Override
    public void print() {
        System.out.println("Поезд «" + event + "», цена " + (price / 100.0) + " руб.");
    }
}