package bettercode.implementation;

public class CreditCardPayment implements IPayment {

    @Override
    public void pay(double amount) {

        System.out.println(
            "Credit card payment: " + amount
        );
    }
}
