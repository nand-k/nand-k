package LLD_Practice.LLD_Practice.PrintOneToHundredSequentially;

public class SharedPrinter {
    private int count=0;
    private final int maximum=100;

    public  synchronized  void print(int threadId)
    {
        while(count<=maximum)
        {
            if(count%10!=threadId)
            {
                try{
                    wait();
                }
                catch (Exception e)
                {
                    System.out.println(e);
                }

            }
            else {
                System.out.println("Printed by Thread"+threadId+" number:"+count);
                count++;
                notifyAll();
            }
        }
    }
}
