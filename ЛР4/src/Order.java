public class Order {
    // protected - поле видно в этом классе и в наследниках
    protected String customer;  // кто заказал
    protected long price;       // сумма заказа в КОПЕЙКАХ

    // Конструктор базового класса: заполняет общие поля
    public Order(String customer, long price) {
        this.customer = customer;
        this.price = price;
    }

    // info() - общая информация о любом заказе.
    // final - наследники не могут его переопределить (изменить)
    public final String info() {
        // Делим на 100.0, чтобы вывести в рублях (например, 150050 -> 1500.5)
        return "Клиент: " + customer + ", сумма: " + (price / 100.0) + " руб.";
    }

    // describe() - метод поведения. Каждый наследник напишет свою версию
    public String describe() {
        return "Обычный заказ";
    }
}
