import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Practice07Test {
    @Test
    void stackReturnsLastItemFirstAndRejectsPopWhenEmpty() {
        Stack<String> stack = new Stack<>();
        stack.push("Меч");
        stack.push("Щит");
        assertEquals(2, stack.size());
        assertEquals("Щит", stack.pop());
        assertEquals("Меч", stack.pop());
        assertTrue(stack.isEmpty());
        assertThrows(IllegalStateException.class, stack::pop);
    }

    @Test
    void pushAllAcceptsASubtypeAndKeepsInsertionOrder() {
        Stack<Number> stack = new Stack<>();
        stack.push(10000L);
        stack.pushAll(List.of(500, 1000));
        assertEquals(1000, stack.pop());
        assertEquals(500, stack.pop());
        assertEquals(10000L, stack.pop());
    }

    @Test
    void pairKeepsBothValues() {
        Pair<String, Integer> pair = Pair.of("Меч", 25);
        assertEquals("Меч", pair.getFirst());
        assertEquals(25, pair.getSecond().intValue());
    }

    @Test
    void maxWorksWithNumbersAndStrings() {
        assertEquals(42, Practice07.max(15, 42, 7).intValue());
        assertEquals("Щит", Practice07.max("Щит", "Меч", "Зелье"));
        assertEquals(9, Practice07.max(1, 2, 9).intValue());
    }
}
