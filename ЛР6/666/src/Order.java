public class Order {
    private int table;  // номер стола
    private int items;  // блюда в заказе

    // throws EmptyOrderException - предупреждение: «этот конструктор может бросить такое исключение»
    public Order(int table, int items) throws EmptyOrderException {
        // Правило (инвариант) варианта: позиций больше 0. Пустой заказ создать нельзя
        if (items <= 0) {
            throw new EmptyOrderException("Заказ пустой: позиций " + items + ", а должно быть больше 0");
        }
        this.table = table;
        this.items = items;
    }

    @Override
    public String toString() {
        return "стол " + table + ", позиций " + items;
    }
}