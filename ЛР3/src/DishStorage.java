import java.util.ArrayList;  // ArrayList - «резиновый» массив: размер растёт сам при добавлении

public class DishStorage {
    // Список блюд. <Dish> означает: в списке лежат только объекты Dish
    private ArrayList<Dish> dishes = new ArrayList<>();

    // Добавить блюдо в хранилище
    public void add(Dish dish) {
        dishes.add(dish);
    }

    // Удалить блюдо. Возвращает true, если такое блюдо было и его удалили.
    // ArrayList.remove ищет блюдо через наш equals - поэтому equals и нужен
    public boolean remove(Dish dish) {
        return dishes.remove(dish);
    }

    // Вывести все блюда с номерами
    public void printAll() {
        for (int i = 0; i < dishes.size(); i++) {            // size() - сколько элементов в списке
            System.out.println((i + 1) + ". " + dishes.get(i)); // get(i) - элемент с индексом i
        }
    }

    // Поиск по категории (критерий варианта 9).
    // Возвращает новый список из подходящих блюд (может быть пустым)
    public ArrayList<Dish> findByCategory(String category) {
        ArrayList<Dish> result = new ArrayList<>();
        for (Dish d : dishes) {                              // for-each: «для каждого блюда d из списка»
            if (d.getCategory().equalsIgnoreCase(category)) { // сравнение строк без учёта регистра
                result.add(d);
            }
        }
        return result;
    }
}
