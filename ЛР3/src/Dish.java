import java.util.Objects;  // Objects.equals и Objects.hash - для методов equals и hashCode

public class Dish {
    private String name;      // название, например "Борщ"
    private String category;  // категория, например "Супы"
    private long price;       // цена в копейках (целое число)
    private int weight;       // вес порции в граммах

    // Конструктор вызывается при создании объекта: new Dish("Борщ", "Супы", 25000, 300).
    // Если данные неправильные - бросаем исключение, и объект не создаётся.
    public Dish(String name, String category, long price, int weight) {
        // Строки не должны быть пустыми. isBlank() - true, если строка пустая или из одних пробелов
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Категория не может быть пустой");
        }
        // Границы для чисел (зафиксированы здесь): цена от 0, вес от 1 до 5000 г
        if (price < 0) {
            throw new IllegalArgumentException("Цена не может быть отрицательной: " + price);
        }
        if (weight <= 0 || weight > 5000) {
            throw new IllegalArgumentException("Вес должен быть от 1 до 5000 г: " + weight);
        }

        // Все проверки пройдены - сохраняем значения в поля объекта.
        // this.name - поле объекта, name - параметр конструктора
        this.name = name;
        this.category = category;
        this.price = price;
        this.weight = weight;
    }

    public String getName()     { return name; }
    public String getCategory() { return category; }

    // Возвращаем цену в копейках (как хранится)
    public long getPrice()      { return price; }

    public int getWeight()      { return weight; }

    // Без него System.out.println(dish) напечатал бы что-то вроде Dish@1b6d3586
    @Override  // помечаем, что переопределяем метод, который уже есть у всех объектов
    public String toString() {
        // Делим на 100.0, чтобы вывести рубли с копейками (например, 19990 -> 199.9)
        return name + " (" + category + "), " + (price / 100.0) + " руб., " + weight + " г";
    }

    // По умолчанию == и equals сравнивают «тот же ли это объект в памяти».
    // Нам нужно сравнивать по содержимому: совпали все поля - блюда равны.
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Dish)) return false;          // сравниваем не с блюдом - точно не равны
        Dish other = (Dish) o;                           // приводим Object к Dish, чтобы видеть поля
        return name.equals(other.name)
                && category.equals(other.category)
                && price == other.price
                && weight == other.weight;
    }

    // Правило Java: если equals говорит «равны», hashCode у объектов обязан совпадать.
    // Objects.hash сам считает такое число из перечисленных полей.
    @Override
    public int hashCode() {
        return Objects.hash(name, category, price, weight);
    }
}