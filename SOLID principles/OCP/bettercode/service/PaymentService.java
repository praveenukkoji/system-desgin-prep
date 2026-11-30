package bettercode.service;

public class PaymentService {

    public void processPayment(
        IPayment payment,
        double amount
    ) {

        payment.pay(amount);

    }
}
