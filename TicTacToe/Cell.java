package LLD_Practice.TicTacToe;

enum Symbol{
    X,O,NULL
}

public class Cell {

    private Symbol symbol=Symbol.NULL;
    public Cell(Symbol symbol)
    {
        this.symbol=symbol;
    }
    public Symbol getSymbol()
    {
        return symbol;
    }

}
