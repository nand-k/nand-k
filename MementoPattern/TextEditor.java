package LLD_Practice.MementoPattern;

//this is originator class
public class TextEditor {

    private String content;

    public void write(String msg)
    {
        this.content=msg;
    }

    public Memento save()
    {
        return new Memento(content);
    }

    public void restorePreviousState(Memento memento)
    {
        this.content=memento.getContent();
    }

    public String showContent()
    {
        return this.content;
    }

}
