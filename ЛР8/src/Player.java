// Данные одного игрока из файла.
public class Player {
    private String name;
    private String team;
    private int goals;
    private int number;

    public Player(String name, String team, int goals, int number) {
        this.name = name;
        this.team = team;
        this.goals = goals;
        this.number = number;
    }

    public String getName()  { return name; }
    public String getTeam()  { return team; }
    public int getGoals()    { return goals; }
    public int getNumber()   { return number; }

    @Override
    public String toString() {
        return name + " (" + team + ", №" + number + ", голов: " + goals + ")";
    }
}
