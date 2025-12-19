package factory;

import notification.*;

public class NotificationFactory {

    public static INotification createNotification(String type) {
        switch (type.toUpperCase()) {
            case "EMAIL":
                return new EmailNotification();
            case "SMS":
                return new SMSNotification();
            case "PUSH":
                return new PushNotification();
            case "WEB":
                return new WebNotification();
            default:
                throw new IllegalArgumentException("Неизвестный тип уведомления");
        }
    }
}