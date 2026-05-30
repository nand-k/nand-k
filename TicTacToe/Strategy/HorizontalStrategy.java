package LLD_Practice.TicTacToe.Strategy;

import LLD_Practice.TicTacToe.Board;

public class HorizontalStrategy implements WinningStrategy{
    @Override
    public boolean check_winner(Board board) {
        int n=board.getColumnCount();
        boolean isSame=true;
        for(int i=0; i<n; i++)
        {
            isSame=true;
            for(int j=1; j<n; j++)
            {
                if(board.getCellValue(i,j-1).equals(board.getCellValue(i,j))) continue;
                isSame=false;
                break;
            }
        }

        return isSame;
    }
}
