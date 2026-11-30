# S – Single Responsibility Principle (SRP)

One class = One responsibility

## Definition

A class should have only one reason to change.

## In simple terms:

A class should be responsible for one particular job, rather than handling multiple unrelated responsibilities.

### Real-world example: E-commerce Order Management

Suppose we have an **_OrderService_** that:

- Creates orders.
- Calculates order totals.
- Saves orders to the database.
- Sends confirmation emails.
- Generates invoices.

This class has too many responsibilities.

# _GO THROUGH BAD CODE_

## Where does it violate SRP?

| Code responsibility         | Why it is a problem             |
| --------------------------- | ------------------------------- |
| Calculating total           | Business calculation changes    |
| Database connection and SQL | Database implementation changes |
| Sending email               | Email provider changes          |
| Generating invoice          | Invoice format changes          |

### Problem:

- If we change the email provider, we need to modify OrderService.
- If we change the invoice generation logic, we again modify OrderService.

One class has multiple reasons to change.

# _GO THROUGH BETTER CODE_

### Separate responsibilities into different classes.

## What improved?

- Order calculation is independent.
- Database operations are independent.
- Email implementation can change without touching order calculation.
- Invoice generation can change independently.

Each class is easier to test.

## Important interview point:

SRP does not mean every class should contain only one method. It means every class should have one cohesive responsibility and one primary reason to change.
