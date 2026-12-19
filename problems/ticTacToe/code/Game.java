package code;

import java.util.*;

public class Game {

    private Board board;
    private int size;
    private Deque<Player> players;
    private List<IObserver> observers;
    private Rule rule;
    private boolean gameOver;
    private RuleFactory ruleFact = new RuleFactory();

    public Game(int size, String gameType)
    {
        this.size = size;
        board = new Board(size);
        players = new ArrayDeque<>();
        rule = ruleFact.getRules(gameType);
        gameOver = false;
        observers = new ArrayList<>();
    }

    public void addPlayer(Player player)
    {
        players.add(player);
    }

    public void addObserver(IObserver observer)
    {
            observers.add(observer);
    }

    public void notify(String msg) {
        for(IObserver observer : observers) {
            observer.update(msg);
        }
    }

    public void play()
    {
        Scanner sc = new Scanner(System.in);
        while (!gameOver)
        {
            Player currentPlayer = players.peekFirst();
            board.displayBoard();
            System.out.println(currentPlayer.getName() + " : Enter position to mark");
            System.out.print("Row : ");
            int row = sc.nextInt();
            System.out.print("Col : ");
            int col = sc.nextInt();

            if (!rule.isValidMove(board, row, col))
            {
                System.out.println("Invalid move. That cell is either taken or out of range. Try again.");
                continue;
            }

            board.markTheCell(row, col, currentPlayer.getSign());
            notify(currentPlayer.getName() + " played (" + row + "," + col + ")");


            if (rule.checkWin(board, currentPlayer.getSign()))
            {
                currentPlayer.incrementScore();
                System.out.println("Winner is : " + currentPlayer.getName() + "  "
                        + currentPlayer.getSign() + "  " + currentPlayer.getScore());
                notify(currentPlayer.getName() + " WINNER ");
                board.displayBoard();
                gameOver = true;
            }
            else if (rule.checkDraw(board))
            {
                System.out.println("Game Draw");
                notify(" GAME DRAW ");
                board.displayBoard();
                gameOver = true;
            }
            else
            {
                players.removeFirst();
                players.addLast(currentPlayer);
            }
        }
    }



}
