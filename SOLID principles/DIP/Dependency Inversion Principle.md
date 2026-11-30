# D – Dependency Inversion Principle (DIP)

Depend on abstractions, not concrete classes

## Definition

High-level modules should not depend on low-level modules. Both should depend on abstractions.

Abstractions should not depend on details. Details should depend on abstractions.

This sounds complicated, so let's understand it with an example.
First understand high-level and low-level modules

### Real-world example:

Consider an e-commerce application.

- OrderService handles order processing. It is a high-level module because it contains business logic.
- EmailService sends emails. It is a low-level module because it provides a technical implementation.

Suppose OrderService directly creates and uses an EmailService object.

Now the order service is tightly coupled to email functionality.

# _GO THROUGH BAD CODE_

## Where does it violate DIP?

Look at this line:

```
private EmailService emailService =
    new EmailService();
```

The high-level module OrderService directly depends on the concrete implementation EmailService.

What happens if the business wants to send notifications through SMS instead of email?

We need to modify OrderService.

What if we want to support both email and SMS?

We need to modify OrderService again.

This creates tight coupling.

# _GO THROUGH BETTER CODE_

Notice something important.

We didn't modify OrderService when switching from email to SMS.

We just injected a different implementation.

## Interview takeaway:

Constructor injection is an example of DI.

Dependency Injection is one of the ways to implement Dependency Inversion, but the two are not the same.
