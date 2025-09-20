

public class GameLauncher {
    public static void main (String[] args) {
        Player p1 = new Player ("Wagner");
        Player p2 = new Player ("Priscila");
        Player p3 = new Player ("Leticia");

        Game jokenpoGame = new Game(p1, p2, p3);

        jokenpoGame.ganhador();
    }
}