package LLD_Practice.StrategyPattern;

public class CreditCard implements PaymentMethod {

    @Override
    public void makePayment() {
        System.out.println("making payment via CreditCard...");
    }
}
