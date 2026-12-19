package code;

public class Admin {

    public static void main(String[] args) {

        Game game = new Game(3, "Standard");

        Player p = new Player(11, "Pranav", new Symbol('X'));
        Player s = new Player(22, "Sacc", new Symbol('O'));

        game.addPlayer(p);
        game.addPlayer(s);
        IObserver notifier = new ConsoleNotification();
        game.addObserver(notifier);

        game.play();


    }
}
