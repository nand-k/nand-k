package LLD_Practice.MementoPattern;

import java.util.ArrayList;
import java.util.Stack;

public class CareTaker {
    Stack<Memento> states =new Stack<>();

    public void saveState(Memento memento)
    {
        states.add(memento);
    }

    public Memento getPreviousState()
    {
        states.pop();

        return states.peek();
    }
}
