package LLD_Practice.StrategyPattern;

public class UPI implements PaymentMethod{

    private String UPI_ID;


    @Override
    public void makePayment(){
        System.out.println("Making payment via UPI");
    }
}
