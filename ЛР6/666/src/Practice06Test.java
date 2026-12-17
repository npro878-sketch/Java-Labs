import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

public class Practice06Test {

    // Тест 1: Проверка, что заказ с 0 позиций выбрасывает наше кастомное исключение
    @Test
    void testEmptyOrderException() {
        // assertThrows проверяет, что код внутри {} выбросит EmptyOrderException
        assertThrows(EmptyOrderException.class, () -> {
            new Order(1, 0);
        }, "Должно выбрасываться исключение при 0 позиций");
    }

    // Тест 2: Проверка, что заказ с отрицательным числом позиций тоже падает
    @Test
    void testNegativeOrderException() {
        assertThrows(EmptyOrderException.class, () -> {
            new Order(1, -5);
        }, "Должно выбрасываться исключение при отрицательном числе позиций");
    }

    // Тест 3: Нормальный случай. Заказ создается без ошибок
    @Test
    void testValidOrder() throws EmptyOrderException {
        // Если исключение не вылетит - тест пройден
        Order order = new Order(5, 3);

        // Проверяем, что toString возвращает правильный текст
        assertEquals("стол 5, позиций 3", order.toString());
    }

    // Тест 4: Проверка парсинга (метод parseNumber)
    @Test
    void testParseNumberValid() {
        // Проверяем, что строка "123" превращается в число 123
        assertEquals(123, Practice06.parseNumber("123"));
        // Пробелы по краям не должны мешать
        assertEquals(42, Practice06.parseNumber(" 42 "));
    }

    // Тест 5: Проверка парсинга с ошибкой (ввели буквы)
    @Test
    void testParseNumberInvalid() {
        // Проверяем, что при вводе "abc" вылетает IllegalArgumentException
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Practice06.parseNumber("abc")
        );

        // Проверяем, что текст ошибки содержит правильное сообщение
        assertTrue(exception.getMessage().contains("не число"));

        // Проверяем, что внутри сохранена причина (cause)
        assertNotNull(exception.getCause(), "Должна быть сохранена причина (NumberFormatException)");
    }

    // Тест 6: Проверка записи в файл (Файловый логгер)
    @Test
    void testFileLogger() {
        // 1. Удаляем старый файл перед тестом (если он есть), чтобы начать с чистого листа
        Path logPath = Path.of("log.txt");
        try {
            Files.deleteIfExists(logPath);
        } catch (Exception e) {
            fail("Не удалось удалить старый лог");
        }

        // 2. Вызываем наш логгер
        FileLogger.writeLog("Тестовая запись");

        // 3. Проверяем, что файл создался и в нем есть наша строка
        assertTrue(Files.exists(logPath), "Файл log.txt должен быть создан");

        try {
            String content = Files.readString(logPath);
            assertTrue(content.contains("Тестовая запись"), "В файле должна быть наша строка");
        } catch (Exception e) {
            fail("Не удалось прочитать файл: " + e.getMessage());
        }
    }
}