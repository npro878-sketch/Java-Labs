import java.util.ArrayList;
import java.util.List;

// Стек хранит элементы в списке. Верх стека — конец списка.
// Последний добавленный элемент достаём первым.
public class Stack<T> {
    private final List<T> items = new ArrayList<>();

    // Добавляем один элемент в конец списка.
    public void push(T item) {
        items.add(item);
    }

    // Удаляем верхний элемент и возвращаем его. Пустой стек вызывает исключение.
    public T pop() {
        if (items.isEmpty()) {
            throw new IllegalStateException("Инвентарь пуст — доставать нечего");
        }
        return items.remove(items.size() - 1);  // Индекс последнего элемента на единицу меньше размера.
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }

    // Добавляем все элементы из другого списка в том же порядке.
    // ? extends T позволяет передать список с элементами типа T или его подтипа.
    // Например, в стек Number можно добавить список Long.

    public void pushAll(List<? extends T> list) {
        items.addAll(list);
    }

    @Override
    public String toString() {
        return items + " (верх — справа)";
    }
}
