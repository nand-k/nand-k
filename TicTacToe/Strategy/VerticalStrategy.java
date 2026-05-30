package LLD_Practice.TicTacToe.Strategy;

import LLD_Practice.TicTacToe.Board;

public class VerticalStrategy implements WinningStrategy{
    @Override
    public boolean check_winner(Board board) {
        int n=board.getColumnCount();
        boolean isSame=true;
        for(int i=0; i<n; i++)
        {
            isSame=true;
            for(int j=1; j<n; j++)
            {
                if(board.getCellValue(j-1,i).equals(board.getCellValue(j,i))) continue;
                isSame=false;
                break;
            }
        }

        return isSame;
    }
}
