public class Main {

    public static void main(String[] args) {

        NotificationService email =
            new EmailService();

        OrderService emailOrderService =
            new OrderService(email);

        emailOrderService.placeOrder();

        NotificationService sms =
            new SmsService();

        OrderService smsOrderService =
            new OrderService(sms);

        smsOrderService.placeOrder();
    }
}