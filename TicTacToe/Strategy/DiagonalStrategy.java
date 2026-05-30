package LLD_Practice.TicTacToe.Strategy;

import LLD_Practice.TicTacToe.Board;

public class DiagonalStrategy implements WinningStrategy{
    @Override
    public boolean check_winner(Board board) {
        int n=board.getColumnCount();
        boolean isSame=true;
        for(int i=1; i<n; i++)
        {
            if(board.getCellValue(i-1,i-1).equals(board.getCellValue(i,i))) continue;
            isSame=false;
            break;
        }

        if(isSame) return true;

        isSame=true;
        for(int i=1; i<n; i++)
        {
            if(board.getCellValue(i-1,n-i-2).equals(board.getCellValue(i,n-i-1))) continue;
            isSame=false;
            break;
        }

        return isSame;


    }
}
