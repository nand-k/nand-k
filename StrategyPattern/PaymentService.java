package LLD_Practice.StrategyPattern;

public class PaymentService {
    private PaymentMethod paymentMethod;

    public void setPaymentMethod(PaymentMethod paymentMethod)
    {
        this.paymentMethod=paymentMethod;
    }

    public void pay()
    {
        paymentMethod.makePayment();
    }
}
