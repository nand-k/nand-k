package LLD_Practice.TicTacToe;

import LLD_Practice.TicTacToe.Strategy.DiagonalStrategy;
import LLD_Practice.TicTacToe.Strategy.HorizontalStrategy;
import LLD_Practice.TicTacToe.Strategy.VerticalStrategy;
import LLD_Practice.TicTacToe.Strategy.WinningStrategy;

import java.util.ArrayList;
import java.util.List;

public class TicTacToeDemo {
    public static void main(String[] args)
    {
        Board board=new Board(3,3);
        List<WinningStrategy> winningStrategyList=new ArrayList<>();
        winningStrategyList.add(new DiagonalStrategy());
        winningStrategyList.add(new HorizontalStrategy());
        winningStrategyList.add(new VerticalStrategy());
        List<Player> playerList=new ArrayList<>();
        playerList.add(new Player(0,Symbol.O));
        playerList.add(new Player(1,Symbol.X));

        GameManager gameManager=new GameManager(playerList,board, winningStrategyList);

        gameManager.startGame();
    }
}
