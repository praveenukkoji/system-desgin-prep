package strategy.payment;

import model.Ticket;

public class CardPaymentStrategy implements PaymentStrategy {
    @Override
    public boolean processPayment(Ticket ticket, double amount) {
        System.out.println("Paid (Rupee) " + amount + " for ticket: " + ticket.getTicketId() + " via CARD");
        return true;
    }
}
