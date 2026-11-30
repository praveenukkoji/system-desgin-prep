package bettercode;

public class Main {

    public static void main(String[] args) {

        PaymentService service = new PaymentService();

        IPayment creditCard = new CreditCardPayment();
        IPayment upi = new UpiPayment();
        IPayment paypal = new PayPalPayment();

        service.processPayment(creditCard, 1000);
        service.processPayment(upi, 2000);
        service.processPayment(paypal, 3000);
    }
}
