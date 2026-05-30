package LLD_Practice.TicTacToe;

public class Board {
    private int n,m;
    Cell[][] board;

    public Board(int n, int m)
    {
        this.board=new Cell[n][n];
    }

    public void setCellValue(Cell cell, int i, int j)
    {
        board[i][j]=cell;
    }

    public Cell getCellValue( int i, int j)
    {
        return board[i][j];
    }

    public void showCurrentState()
    {
        for(int i=0; i<n; i++)
        {
            for(int j=0; j<n; j++)
            {
                System.out.println(board[j][i]+" | ");
            }
            System.out.println("\n");

        }
    }

    public int getColumnCount()
    {
        return n;
    }

}
