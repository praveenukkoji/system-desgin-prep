# O – Open/Closed Principle (OCP)

Open for extension, closed for modification

## Definition

Software entities (classes, methods, modules) should be:

- Open for extension: We should be able to add new functionality.
- Closed for modification: We should avoid modifying existing, tested code whenever new functionality is introduced.

## In simple terms:

When a new requirement comes, we should be able to add new code instead of repeatedly modifying existing code.

### Real-world example: Payment Processing

Imagine you are developing an e-commerce application.

Initially, your application supports:

- Credit Card payments.
- UPI payments.

**_Later, the business asks you to support:_**

- PayPal.
- Net Banking.
- Wallet payments.

# GO THROUGH BAD CODE

## Where does it violate OCP?

Look at these lines:

```
if (paymentType.equals("CREDIT_CARD")) {}

else if (paymentType.equals("UPI")) {}

else if (paymentType.equals("PAYPAL")) {}
```

Every time a new payment method is introduced, we must modify **_PaymentService_**.

Imagine adding 10 payment methods. We keep modifying the same class.

### Problems:

1. Existing code keeps changing.
2. Risk of introducing bugs into existing payment methods.
3. The class becomes difficult to maintain.
4. Unit testing becomes harder as conditions increase.

# GO THROUGH BETTER CODE

### Use an interface and polymorphism.

Now imagine the business asks for a new payment method: **_Net Banking_**.

We simply add another class:

```
public class NetBankingPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Net banking: " + amount);
    }
}
```

We do not need to modify PaymentService.

## Important interview point:

- At compile time, Java knows that payment is a Payment reference.

- At runtime, Java invokes the overridden method of UpiPayment.

- OCP is commonly achieved using interfaces, abstraction, polymorphism, Strategy Pattern, and dependency injection.
