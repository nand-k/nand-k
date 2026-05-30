package LLD_Practice.StrategyPattern;

public class Main {
    public static void main(String[] args)
    {
        PaymentService paymentService = new PaymentService();
        DebitCard debitCard =new DebitCard();
        CreditCard creditCard =new CreditCard();


        paymentService.setPaymentMethod(debitCard);
        paymentService.pay();

        paymentService.setPaymentMethod(new UPI());
        paymentService.pay();
    }
}
