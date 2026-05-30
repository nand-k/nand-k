package LLD_Practice.LLD_Practice.MultiThreading;


class DeadLock{
    final Object lock1 = new Object();
    final Object lock2 = new Object();

    public void m1() {
        synchronized (lock1) {
            System.out.println("T1 got lock1");
//            try {
//                Thread.sleep(10000);
//            }
//            catch (Exception e)
//            {
//                System.out.println(e);
//            }

            synchronized (lock2) {
                System.out.println("T1 got lock2");
            }
        }
    }

    public void m2() {
        synchronized (lock2) {
            System.out.println("T2 got lock2");
            synchronized (lock1) {
                System.out.println("T2 got lock1");
            }
        }
    }

}

class Printer{
    int n;
    public Printer(int n)
    {
        this.n=n;
    }
    int i=1;


    public synchronized void printEvenNumbers() {

            while(i<=n)
            {
                if(i%2!=0)
                {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                else{
                    System.out.println(Thread.currentThread().getName()+" Printed By event Thread: "+i);
                    i++;
                    notifyAll();
                }
            }
    }

    public synchronized void printOddNumbers() {

        while(i<=n)
        {
            if(i%2==0)
            {
                try {
                    wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            else {
                System.out.println(Thread.currentThread().getName()+" Printed By Odd thread: "+i);
                i++;
                notifyAll();
            }
        }

    }
}



public class Main {

    public static void main(String[] args) {

        DeadLock deadLock= new DeadLock();

        Thread thread1= new Thread(deadLock::m1);
        Thread thread2= new Thread(deadLock::m2);
        thread1.start();
        thread2.start();
//        Printer  p= new Printer(10);
//        Thread t1=new Thread(()->p.printEvenNumbers());
//        Thread t2=new Thread(()->p.printOddNumbers());
//        t1.start();
//        t2.start();



    }

}
