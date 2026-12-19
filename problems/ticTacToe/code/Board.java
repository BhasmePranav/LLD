package code;

public class Board {

    private Symbol[][] board;
    private int size;
    private Symbol emptyCell;


    public Board(int size)
    {
        this.size  = size;
        board = new Symbol[size][size];
        emptyCell = new Symbol('-');
        for(int i = 0;i<size;i++)
        {
            for(int j = 0;j<size;j++)
            {
                board[i][j] = emptyCell;
            }
        }
    }

    public Symbol getEmptyCell()
    {
        return emptyCell;
    }


    public Symbol getCellSymbol(int row, int col)
    {
        if(row < 0 || row >= size || col < 0 || col >= size)    return emptyCell;
        return board[row][col];
    }

    public boolean isCellEmpty(int row, int col)
    {
        if(row < 0 || row >= size || col < 0 || col >= size)    return false;
        return board[row][col] == emptyCell;
    }

    public boolean markTheCell(int row, int col, Symbol s)
    {
        if(row < 0 || row >= size || col < 0 || col >= size)    return false;
        if(!isCellEmpty(row, col))   return false;
        board[row][col] = s;
        return true;
    }


    public void displayBoard()
    {
        System.out.println();
        System.out.print("   ");
        for(int i  = 0;i<size;i++)
        {
            System.out.print(i+"  ");
        }
        System.out.println();
        for(int i = 0;i<size;i++)
        {
            System.out.print(i+"  ");
            for(int j = 0;j<size;j++)
            {
                System.out.print(board[i][j].getSymbol() + "  ");
            }
            System.out.println();
        }
    }

    public int getSize()
    {
        return size;
    }




}
