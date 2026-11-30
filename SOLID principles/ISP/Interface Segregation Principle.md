# I – Interface Segregation Principle (ISP)

Small, specific interfaces

## Definition

Clients should not be forced to depend on methods they do not use.

## In simple terms:

Instead of creating one large interface containing many unrelated methods, create multiple smaller interfaces.

### Real-world example: Employee Management System

Imagine a company has different employee types:

- Developer
- Manager
- Tester

Developers write code.
Managers manage teams.
Testers test applications.

But someone creates a single interface containing all these responsibilities.

# _GO THROUGH BAD CODE_

## Where does it voilate ISP?

Look at the methods:

```
public interface Employee {

    void writeCode();
    void manageTeam();
    void testApplication();

}
```

A developer does not necessarily manage a team.
A manager does not necessarily write code or test applications.
A tester does not necessarily manage a team.

Developer, Manager and Tester classes are forced to implement unnecessary methods.

**The problem is the interface is too broad.**

# _GO THROUGH BETTER CODE_

Now each class implements only the capabilities it requires.

## Real-world Spring Boot example

Consider a notification system.

A large interface might look like:

```
public interface NotificationService {

    void sendEmail(String message);

    void sendSms(String message);

    void sendPushNotification(String message);

}
```

If the SMS implementation only sends SMS, it should not be forced to implement email and push notifications.

Instead:

```
public interface EmailNotifier {
    void sendEmail(String message);
}

public interface SmsNotifier {
    void sendSms(String message);
}

public interface PushNotifier {
    void sendPushNotification(String message);
}
```

Implementation's :

```
@Service
public class SmsNotificationService implements SmsNotifier {

    @Override
    public void sendSms(String message) {
        System.out.println("SMS sent: " + message);
    }
}
```

```
@Service
public class EmailNotificationService implements EmailNotifier {

    @Override
    public void sendEmail(String message) {
        System.out.println("Email sent: " + message);
    }
}
```

```
@Service
public class PushNotificationService implements PushNotifier
{
    @Override
    public void sendPushNotification(String message) {
      System.out.println("Push Notification sent: " + message);
    }
}
```

## Interview Takeway:

A fat interface creates unnecessary coupling between implementations and clients. Prefer role-based, smaller interfaces.
