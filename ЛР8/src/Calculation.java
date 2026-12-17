// Задаёт, какое число взять из элемента для подсчёта суммы.
@FunctionalInterface
public interface Calculation<T> {
    double calculate(T value);
}
