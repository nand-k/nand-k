package LLD_Practice.TicTacToe.Strategy;

import LLD_Practice.TicTacToe.Board;

public interface WinningStrategy {
    public boolean check_winner(Board board);
}
