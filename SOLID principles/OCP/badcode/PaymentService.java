package badcode;


public class PaymentService {

    public void processPayment(
        String paymentType,
        double amount
    ) {

        if (paymentType.equals("CREDIT_CARD")) {

            System.out.println(
                "Processing credit card: " + amount
            );

        } else if (paymentType.equals("UPI")) {

            System.out.println(
                "Processing UPI: " + amount
            );

        } else if (paymentType.equals("PAYPAL")) {

            System.out.println(
                "Processing PayPal: " + amount
            );

        }
    }
}
