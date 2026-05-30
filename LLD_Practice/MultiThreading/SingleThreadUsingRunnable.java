package LLD_Practice.LLD_Practice.MultiThreading;

public class SingleThreadUsingRunnable implements Runnable{
    public void run()
    {
        //do some work

        for (int i=0; i<10; i++)
        {
            System.out.println( Thread.currentThread().getName()+" ->num: "+i);
        }
    }
}
