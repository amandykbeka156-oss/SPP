import factory.NotificationFactory;
import notification.INotification;

public class Main {
    public static void main(String[] args) {

        INotification notification =
                NotificationFactory.createNotification("Web");

        notification.prepareMessage();
        notification.send();

        System.out.println(notification.getStatus());
    }
}