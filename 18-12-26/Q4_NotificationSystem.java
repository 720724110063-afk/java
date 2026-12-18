class Notification {
    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }

    // This is an overload, not an override, because the parameter type differs.
    public void sendNotification(Object message) {
        System.out.println("Email Notification (Object): " + message);
    }
}

class SMSNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class Q4_NotificationSystem {
    static void notifyUser(Notification notification, String message) {
        notification.sendNotification(message);
    }

    public static void main(String[] args) {
        Notification[] notifications = {
            new EmailNotification(),
            new SMSNotification(),
            new PushNotification()
        };

        for (Notification n : notifications) {
            notifyUser(n, "Your account update is available.");
        }

        System.out.println("\nDifferent parameter type means overloading:");
        EmailNotification email = new EmailNotification();
        email.sendNotification((Object) "Hello");
    }
}

/*
- sendNotification(Object) does not override sendNotification(String).
- Parameter list changes create overloading, not overriding.
- Return type changes alone do not create a different overload.
- @Override makes the compiler check that a real override exists.
- If @Override is placed on sendNotification(Object), compilation fails.
*/
