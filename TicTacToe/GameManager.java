package LLD_Practice.TicTacToe;

import LLD_Practice.TicTacToe.Strategy.WinningStrategy;

import java.util.List;

enum GameStatus{
    FINISHED,IN_PROGRESS
}
public class GameManager {
    private List<Player> playerList;
    private Board board;
    private List<WinningStrategy> winningStrategyList;
    private int totalMove=0;

    public GameManager(List<Player>playerList,Board board,List<WinningStrategy> winningStrategyList)
    {
        this.playerList=playerList;
        this.board=board;
        this.winningStrategyList=winningStrategyList;
    }


    public void startGame()
    {
        GameStatus gameStatus=GameStatus.IN_PROGRESS;
        int n=board.getColumnCount();
        while(gameStatus.equals(GameStatus.IN_PROGRESS) || totalMove<n*n)
        {
            for(Player player : playerList)
            {
                board.showCurrentState();
                player.makeNextMove(board);
                totalMove+=1;

                for(WinningStrategy winningStrategy: winningStrategyList)
                {
                    if(!winningStrategy.check_winner(board)) continue;

                    System.out.println("Winner is Player:"+player.getId());
                    gameStatus=GameStatus.FINISHED;
                    break;
                }

                if(gameStatus.equals(GameStatus.FINISHED) || totalMove>=n*n) break;

            }
        }
        if(totalMove==n*n)
        {
            System.out.println("Match is tied...");
        }
    }


}
