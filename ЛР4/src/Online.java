// extends Order - «Online - это тоже Order, плюс что-то своё»
public class Online extends Order {
    private String address;  // дополнительное поле: адрес доставки

    public Online(String customer, long price, String address) {
        super(customer, price);  // super(...) - вызвать конструктор Order и заполнить общие поля
        this.address = address;  // а своё поле заполняем сами
    }

    @Override  // переопределяем describe() из Order своей версией
    public String describe() {
        return "Онлайн-заказ, доставка по адресу: " + address;
    }
}