package strategy.payment;

import model.Ticket;

public class CashPaymentStrategy implements PaymentStrategy {
    @Override
    public boolean processPayment(Ticket ticket, double amount) {
        System.out.println("Paid (Rupee) " + amount + " for ticket: " + ticket.getTicketId() + " via CASH");
        return true;
    }
}
