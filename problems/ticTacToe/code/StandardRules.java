package code;

public class StandardRules implements Rule
{
    @Override
    public boolean checkWin(Board board, Symbol symbol) {
        int size = board.getSize();
        if (size == 0) {
            return false;
        }

        boolean mainDiagonalWin = true;
        boolean antiDiagonalWin = true;

        for (int i = 0; i < size; i++) {
            boolean rowWin = true;
            boolean columnWin = true;

            for (int j = 0; j < size; j++) {
                if (board.getCellSymbol(i, j) != symbol) {
                    rowWin = false;
                }
                if (board.getCellSymbol(j, i) != symbol) {
                    columnWin = false;
                }
            }

            if (rowWin || columnWin) {
                return true;
            }

            if (board.getCellSymbol(i, i) != symbol) {
                mainDiagonalWin = false;
            }
            if (board.getCellSymbol(i, size - 1 - i) != symbol) {
                antiDiagonalWin = false;
            }
        }

        return mainDiagonalWin || antiDiagonalWin;
    }

    @Override
    public boolean checkDraw(Board board) {

        int size = board.getSize();

        for(int i = 0;i<size;i++)
        {
            for(int j = 0;j<size;j++)
            {
                if(board.getCellSymbol(i, j) == board.getEmptyCell())   return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValidMove(Board board, int row, int col) {

        return board.isCellEmpty(row, col);
    }
}
