package LLD_Practice.MementoPattern;

public class Client {

    public static void main(String[] args)
    {
        TextEditor textEditor =new TextEditor();
        CareTaker careTaker = new CareTaker();


        textEditor.write("first");
        careTaker.saveState(textEditor.save());

        textEditor.write("second");
        careTaker.saveState(textEditor.save());
        System.out.println(textEditor.showContent());


        textEditor.restorePreviousState(careTaker.getPreviousState());

        System.out.println(textEditor.showContent());
    }

}
