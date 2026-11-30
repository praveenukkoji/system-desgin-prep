package bettercode.service;

public class OrderCalculator {

    public double calculateTotal(Order order) {

        return order.getItems()
            .stream()
            .mapToDouble(item ->
                item.getPrice() * item.getQuantity()
            )
            .sum();
    }
}
