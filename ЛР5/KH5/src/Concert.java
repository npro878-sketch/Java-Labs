public class Concert extends Ticket implements Printable, Cancelable {
    public Concert(String event, long price) {
        super(event, price);
    }

    @Override
    public long refundAmount() {
        return (long) (price * 0.7); // возврат 70%
    }

    @Override
    public void print() {
        System.out.println("Концерт «" + event + "», цена " + (price / 100.0) + " руб.");
    }
}