package LLD_Practice.LLD_Practice;

import java.io.*;
import java.sql.Time;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;



public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException, InterruptedException {
        Instant start = Instant.now();
        Thread t1 = new Thread(()->{
            for(int i=0;i<5;i++){
                try{
                    System.out.println("t1:"+i);
                    Thread.sleep(1000);
                }
                catch (Exception e){

                }
            }
        });
        Thread t2 = new Thread(()->{
            for(int i=0;i<5;i++){
                try{
                    System.out.println("t2:"+i);
                    Thread.sleep(1000);
                }
                catch (Exception e){

                }
            }
        });
        Thread t3 = new Thread(()->{
            for(int i=0;i<5;i++){
                try{
                    System.out.println("t3:"+i);
                    Thread.sleep(1000);
                }
                catch (Exception e){

                }
            }
        });
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();

        LocalDateTime et = LocalDateTime.now();
        System.out.println("Main Ended");
    }
}
