package LLD_Practice.LLD_Practice.PrintOneToHundredSequentially;

public class PrinterTask implements Runnable{
    private SharedPrinter sharedPrinter;
    private int threadId;

    public PrinterTask(int threadId, SharedPrinter printer)
    {
        this.threadId=threadId;
        this.sharedPrinter=printer;
    }
    @Override
    public void run()
    {
        sharedPrinter.print(threadId);
    }
}
