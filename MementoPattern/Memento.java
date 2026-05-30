package LLD_Practice.MementoPattern;


//snapshots
public class Memento {
    private final String content;

    public Memento(String content)
    {
        this.content=content;
    }

    String getContent()
    {
        return this.content;
    }
}
