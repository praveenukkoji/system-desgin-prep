package bettercode.implementation;

public class UpiPayment implements IPayment {

    @Override
    public void pay(double amount) {

        System.out.println(
            "UPI payment: " + amount
        );
    }
}
