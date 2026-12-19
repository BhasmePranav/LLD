package code;

public interface Rule {

    public boolean checkWin(Board board, Symbol symbol );

    public boolean checkDraw(Board board);

    public boolean isValidMove(Board board, int row, int col);


}
