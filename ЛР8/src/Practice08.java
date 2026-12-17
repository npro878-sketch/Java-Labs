import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Practice08 {

    public static void main(String[] args) {
        System.out.println("Кудрявский Никита Сергеевич, БОМ31ТВР, вариант 9");

        // Читаем игроков из players.txt.
        List<Player> players = PlayerUtils.readPlayers();
        System.out.println("Прочитано игроков: " + players.size());

        // Собираем игроков по командам и считаем имена без повторов.
        Map<String, List<Player>> byTeam = new TreeMap<>();
        Set<String> names = new TreeSet<>();
        for (Player p : players) {
            byTeam.computeIfAbsent(p.getTeam(), team -> new ArrayList<>()).add(p);
            names.add(p.getName());
        }
        System.out.println("\nИгроки по командам:");
        for (String team : byTeam.keySet()) {
            System.out.print("  " + team + ":");
            for (Player p : byTeam.get(team)) {
                System.out.print(" " + p.getName());
            }
            System.out.println();
        }

        System.out.println("\nУникальные имена: " + names);
        System.out.println("Уникальных имён: " + names.size() + ", всего игроков: " + players.size());

        // Сортируем копию списка и выводим до трёх лучших игроков.
        // reversed() ставит игроков с большим числом голов первыми.
        Comparator<Player> byGoalsDesc = Comparator.comparingInt(Player::getGoals).reversed();
        List<Player> sorted = new ArrayList<>(players);
        sorted.sort(byGoalsDesc);
        System.out.println("\nТоп-3 по голам:");
        for (int i = 0; i < 3 && i < sorted.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + sorted.get(i));
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("\nВведите порог голов (целое число): ");
        if (!sc.hasNextInt()) {
            System.out.println("Порог должен быть целым числом.");
            return;
        }
        int firstLimit = sc.nextInt();

        // Второй порог берём не ниже максимума, чтобы никто его не превысил.
        long emptyLimit = sorted.isEmpty() ? 0 : sorted.get(0).getGoals();
        if (emptyLimit == firstLimit) {
            emptyLimit++;
        }
        System.out.println("Второй порог для пустой выборки: " + emptyLimit);
        // Делаем строку из игрока, печатаем её и получаем число голов для суммы.
        Function<Player, String> toLine = p -> p.getName() + ": " + p.getGoals() + " голов";
        Consumer<String> printer = System.out::println;
        Calculation<Player> goalsOf = p -> p.getGoals();

        System.out.println("\nСумма голов всех игроков: " + PlayerUtils.sum(players, goalsOf));
        for (long limit : new long[]{firstLimit, emptyLimit}) {
            Predicate<Player> above = p -> p.getGoals() > limit;
            List<Player> selected = PlayerUtils.filter(players, above);
            System.out.println("\nГолов больше " + limit + " (найдено " + selected.size() + "):");
            for (Player p : selected) {
                printer.accept(toLine.apply(p));// apply готовит строку, accept печатает её.
            }
            System.out.println("Сумма голов (порог " + limit + "): " + PlayerUtils.sum(selected, goalsOf));
        }
    }
}
