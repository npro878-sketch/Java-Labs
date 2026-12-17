public class Cinema extends Ticket implements Printable, Cancelable {
    public Cinema(String event, long price) {
        super(event, price);
    }

    @Override
    public long refundAmount() {
        return (long) (price * 0.5); // возврат 50%
    }

    @Override
    public void print() {
        System.out.println("Кино «" + event + "», цена " + (price / 100.0) + " руб.");
    }
}