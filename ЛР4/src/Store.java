public class Store extends Order {
    private String pickupCode;  // дополнительное поле: код для самовывоза

    public Store(String customer, long price, String pickupCode) {
        super(customer, price);
        this.pickupCode = pickupCode;
    }

    @Override
    public String describe() {
        return "Заказ в магазине, самовывоз по коду: " + pickupCode;
    }
}