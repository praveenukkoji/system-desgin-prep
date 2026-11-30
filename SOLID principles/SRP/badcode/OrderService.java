package badcode;

public class OrderService {

    public void createOrder(Order order) {

        // 1. Business logic: Calculate total
        double total = 0;

        for (Item item : order.getItems()) {
            total += item.getPrice() * item.getQuantity();
        }

        order.setTotal(total);

        // 2. Database responsibility
        Connection connection = DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/shop",
            "postgres",
            "password"
        );

        PreparedStatement statement =
            connection.prepareStatement(
                "INSERT INTO orders(total) VALUES (?)"
            );

        statement.setDouble(1, total);
        statement.executeUpdate();

        // 3. Email responsibility
        System.out.println(
            "Sending confirmation email to "
            + order.getCustomerEmail()
        );

        // 4. Invoice responsibility
        System.out.println(
            "Generating invoice for order "
            + order.getId()
        );
    }
}
