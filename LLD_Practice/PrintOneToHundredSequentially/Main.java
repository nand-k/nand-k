package LLD_Practice.LLD_Practice.PrintOneToHundredSequentially;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

public class Main {
    public static void main(String[] args) {

        SharedPrinter printer=new SharedPrinter();
        ExecutorService executor= Executors.newFixedThreadPool(10);

        for(int i=0; i<10; i++)
        {
            executor.submit(new PrinterTask(i,printer));
        }
        executor.shutdown();
    }
}
