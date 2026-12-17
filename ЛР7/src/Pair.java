// Пара хранит два значения, например название предмета и урон.
public class Pair<A, B> {
    private A first;
    private B second;

    // Пару снаружи создаём через Pair.of.
    private Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }

    // of создаёт пару из двух переданных значений.
    // Java определяет типы A и B по этим значениям.
    public static <A, B> Pair<A, B> of(A first, B second) {
        return new Pair<>(first, second);
    }

    public A getFirst()  { return first; }
    public B getSecond() { return second; }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}
