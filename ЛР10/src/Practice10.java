import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public class Practice10 {
    public static void main(String[] args) {
        System.out.println("Кудрявский Никита Сергеевич, БОМ31ТВР, вариант 9");

        List<Player> players; //упорядоченная коллекция игроков
        try {
            players = PlayerUtils.readPlayers(Path.of("players.txt"));
        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл: " + e.getMessage());
            return;
        }

        System.out.println("Прочитано игроков: " + players.size());
        System.out.println("Имена игроков с 10 голами и больше: "
                + PlayerUtils.namesWithAtLeastTenGoals(players));
        System.out.println("Всего голов: " + PlayerUtils.totalGoals(players));

        //Третий коныеер на проверку на хотя бы один и все
        boolean any = players.stream().anyMatch(player -> player.getGoals() >= 10); //есть хотя бы один подходящий
        boolean all = players.stream().allMatch(player -> player.getGoals() >= 10);// все
        System.out.println("Хотя бы один забил 10 или больше: " + any);
        System.out.println("Все забили 10 или больше: " + all);

        PlayerUtils.groupByTeam(players).forEach((team, members) ->
                System.out.println(team + ": "
                        + members.stream().map(Player::getName).toList()));

        System.out.println("Поиск на исходном списке:");
        showBest(PlayerUtils.findBest(players));
        System.out.println("Поиск на пустом списке:");
        showBest(PlayerUtils.findBest(List.of()));

        // LocalDate хранит дату матча, getDayOfWeek возвращает день недели.
        LocalDate matchDate = LocalDate.of(2026, 12, 5);
        System.out.println("Дата матча: " + matchDate + ", день недели: " + matchDate.getDayOfWeek());
    }
//showBest сначала с результатом поиска по всем игрокам, потом с результатом поиска по пустому списку
    //Внутри каждого вызова обе проверки работают с одним и тем же best
    static void showBest(Optional<Player> best) {
        // Если игрок найден, map делает строку. Для пустого результата orElse даёт готовый текст.
        String report = best.map(player -> player.getName() + ": " + player.getGoals() + " голов")
                .orElse("Нет данных");
        System.out.println("Строка отчёта: " + report);

        try {
            // Здесь нужен сам объект. Если его нет, создаём исключение со своим сообщением.
            Player player = best.orElseThrow(
                    () -> new NoSuchElementException("Нет данных для выбора лучшего игрока"));
            System.out.println("Объект: " + player.getName() + ", голов: " + player.getGoals());
        } catch (NoSuchElementException e) {
            // Показываем тип и сообщение. После этого программа продолжит работу.
            System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}

//	Запускает программу, вызывает методы и выводит результаты
