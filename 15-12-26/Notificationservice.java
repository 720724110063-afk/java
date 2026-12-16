
class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification e) {
        super(e.recipient, e.message);
        subject = e.subject;
        attachment = e.attachment;
    }

    void send() {
        System.out.println("Email to: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phone;
    int limit;

    SMSNotification(String recipient, String message,
                    String phone, int limit) {
        super(recipient, message);
        this.phone = phone;
        this.limit = limit;
    }

    SMSNotification(SMSNotification s) {
        super(s.recipient, s.message);
        phone = s.phone;
        limit = s.limit;
    }

    void send() {
        System.out.println("SMS to: " + phone);
        if (message.length() > limit) {
            message = message.substring(0, limit);
        }
        System.out.println("Message: " + message);
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    PushNotification(PushNotification p) {
        super(p.recipient, p.message);
        deviceId = p.deviceId;
        priority = p.priority;
    }

    void send() {
        System.out.println("Push to: " + recipient);
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
        System.out.println("Message: " + message);
    }
}

public class Notificationservice {
    public static void main(String[] args) {

        EmailNotification e = new EmailNotification(
            "Gokul", "Welcome to our service",
            "Welcome", true);

        SMSNotification s = new SMSNotification(
            "Gokul", "Welcome to our notification service",
            "9876543210", 10);

        PushNotification p = new PushNotification(
            "Gokul", "New message received",
            "DEV101", "High");

        System.out.println("EMAIL");
        EmailNotification e2 = new EmailNotification(e);
        e2.send();

        System.out.println("\nSMS");
        SMSNotification s2 = new SMSNotification(s);
        s2.send();

        System.out.println("\nPUSH");
        PushNotification p2 = new PushNotification(p);
        p2.send();
    }
}