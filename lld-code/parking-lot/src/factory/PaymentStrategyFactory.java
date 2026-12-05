package factory;

import enums.PaymentMode;
import strategy.payment.CardPaymentStrategy;
import strategy.payment.CashPaymentStrategy;
import strategy.payment.PaymentStrategy;
import strategy.payment.UpiPaymentStrategy;

import javax.smartcardio.Card;

public class PaymentStrategyFactory {
    public static PaymentStrategy create(PaymentMode type) {
        return switch (type) {
            case CASH -> new CashPaymentStrategy();
            case UPI -> new UpiPaymentStrategy();
            case CARD -> new CardPaymentStrategy();
        };
    }
}
