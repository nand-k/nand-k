package LLD_Practice.StrategyPattern;

public class DebitCard implements PaymentMethod{
    @Override
    public void makePayment() {
        System.out.println("making payment via DebitCard...");
    }
}
