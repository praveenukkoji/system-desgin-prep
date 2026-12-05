package strategy.payment;

import model.Ticket;

public class UpiPaymentStrategy implements PaymentStrategy {
    @Override
    public boolean processPayment(Ticket ticket, double amount) {
        System.out.println("Paid (Rupee) " + amount + " for ticket: " + ticket.getTicketId() + " via UPI");
        return true;
    }
}
