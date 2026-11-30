public class OrderService {

    private EmailService emailService =
        new EmailService();

    public void placeOrder() {

        System.out.println("Order placed");

        emailService.sendEmail(
            "Your order has been confirmed"
        );
    }
}
