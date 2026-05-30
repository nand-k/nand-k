package LLD_Practice.TicTacToe;

import java.util.Scanner;

public class Player {
    private int id;
    private Symbol symbol;


    public Player(int id, Symbol symbol)
    {
        this.id=id;
        this.symbol=symbol;
    }
    public int getId()
    {
        return id;
    }

    public void makeNextMove(Board board)
    {
        board.showCurrentState();
        Scanner scanner = new Scanner(System.in);
        boolean validMove=false;
        int n=board.getColumnCount();
        int x=0,y=0;
        while(!validMove)
        {
            System.out.print(id +"Enter row,col: ");
             x = scanner.nextInt();
//            System.out.print("Enter your col: ");
            y= scanner.nextInt();

            if(x<0 || y<0 || x>=n || y>=n || board.getCellValue(x,y).getSymbol()!=Symbol.NULL)
            {

                System.out.println("Invalid move. Try again...");
            }
            else
            {
                validMove=true;
                board.setCellValue(new Cell(symbol),x,y);
            }

        }
        scanner.close();
    }
}
