import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TicketServiceTest {

    // Тест 1: Проверка логики возврата для Кино (50%)
    @Test
    void testCinemaRefund() {
        // 450 руб = 45000 коп. Возврат 50% = 22500 коп.
        Cinema cinema = new Cinema("Дюна", 45000L);
        assertEquals(22500L, cinema.refundAmount(), "Кино должно возвращать 50%");
    }

    // Тест 2: Проверка логики возврата для Концерта (70%)
    @Test
    void testConcertRefund() {
        // 3000 руб = 300000 коп. Возврат 70% = 210000 коп.
        Concert concert = new Concert("Рок-фестиваль", 300000L);
        assertEquals(210000L, concert.refundAmount(), "Концерт должен возвращать 70%");
    }

    // Тест 3: Проверка логики возврата для Поезда (минус 200 руб.)
    @Test
    void testTrainRefund() {
        // 2500 руб = 250000 коп. Минус 200 руб (20000 коп) = 230000 коп.
        Train train = new Train("Хабаровск — Владивосток", 250000L);
        assertEquals(230000L, train.refundAmount(), "Поезд должен возвращать цену минус 200 руб");
    }

    // Тест 4: Проверка сервиса (суммирование возвратов)
    @Test
    void testTotalRefundService() {
        Cinema cinema = new Cinema("Дюна", 45000L);      // 22500
        Concert concert = new Concert("Рок-фестиваль", 300000L); // 210000
        Train train = new Train("Поезд", 250000L);       // 230000

        Cancelable[] items = {cinema, concert, train};
        TicketService service = new TicketService(new Ticket[0]); // Массив билетов тут не важен

        // Сумма: 22500 + 210000 + 230000 = 462500 коп.
        assertEquals(462500L, service.totalRefund(items), "Сумма возвратов посчитана неверно");
    }

    // Тест 5: Проверка отбора (Selection)
    @Test
    void testSelectionLogic() {
        Cinema cinema = new Cinema("Дюна", 45000L); // возврат 22500

        // Отбираем билеты с возвратом больше 20000 коп. (200 руб)
        Selection moreThan200 = ticket -> ticket.refundAmount() > 20000L;

        assertTrue(moreThan200.test(cinema), "Кино (возврат 22500) должно пройти порог 20000");

        Cinema cheapCinema = new Cinema("Дешевое кино", 30000L); // возврат 15000
        assertFalse(moreThan200.test(cheapCinema), "Дешевое кино (возврат 15000) не должно проходить порог");
    }
}