public class OrderService {

    private final NotificationService notificationService;

    public OrderService(
        NotificationService notificationService
    ) {
        this.notificationService = notificationService;
    }

    public void placeOrder() {

        System.out.println("Order placed");

        notificationService.sendNotification(
            "Your order has been confirmed"
        );
    }
}
