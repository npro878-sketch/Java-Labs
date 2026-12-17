public interface Cancelable {
    long refundAmount();  // сколько вернут при отмене (в копейках)

    // default-метод: у него есть готовый код прямо в интерфейсе.
    // Классам не нужно его писать - он достаётся им бесплатно
    default void cancel() {
        // Делим на 100.0 для вывода в рублях
        System.out.println("Билет отменён, к возврату: " + (refundAmount() / 100.0) + " руб.");
    }
}