package bettercode.implementation;

public class PayPalPayment implements IPayment {

    @Override
    public void pay(double amount) {

        System.out.println(
            "PayPal payment: " + amount
        );
    }
}
