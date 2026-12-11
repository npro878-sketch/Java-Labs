public class Player {
    private final String name;
    private final String team;
    private final int goals;

    // Сохраняем три поля игрока, которые прочитали из файла.
    public Player(String name, String team, int goals) {
        this.name = name;
        this.team = team;
        this.goals = goals;
    }

    public String getName() {
        return name;
    }

    public String getTeam() {
        return team;
    }

    public int getGoals() {
        return goals;
    }
}

//	Хранит имя игрока, его команду и число голов