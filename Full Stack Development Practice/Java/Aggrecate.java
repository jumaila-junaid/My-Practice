public class Aggrecate {
    public static void main(String[] args) {
        Team1 obj = new Team1("India");

        Player1 ob = new Player1("Dhoni", obj);
        ob.display();
    }
}

class Team1 {
    String teamname;

    public Team1(String teamname) {
        this.teamname = teamname;
    }
}

class Player1 {
    String playername;
    Team1 team;

    public Player1(String playername, Team1 team) {
        this.playername = playername;
        this.team = team;
    }

    public void display() {
        System.out.println(team.teamname + " " + playername);
    }
}
