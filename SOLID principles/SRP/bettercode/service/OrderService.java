package bettercode.service;

import bettercode.notification.EmailService;
import bettercode.repository.OrderRepository;
import bettercode.invoice.InvoiceService;
import bettercode.utils.OrderCalculator;

public class OrderService {

    private final OrderCalculator calculator;
    private final OrderRepository repository;
    private final EmailService emailService;
    private final InvoiceService invoiceService;

    public OrderService(
        OrderCalculator calculator,
        OrderRepository repository,
        EmailService emailService,
        InvoiceService invoiceService
    ) {
        this.calculator = calculator;
        this.repository = repository;
        this.emailService = emailService;
        this.invoiceService = invoiceService;
    }

    public void createOrder(Order order) {

        double total = calculator.calculateTotal(order);

        order.setTotal(total);

        repository.save(order);

        emailService.sendConfirmation(order);

        invoiceService.generateInvoice(order);
    }
}
