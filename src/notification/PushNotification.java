package notification;

public class PushNotification implements INotification {

    private String userId;
    private String platform;
    private String status;

    public PushNotification() {
        this.userId = "user123";
        this.platform = "Android";
    }

    @Override
    public void prepareMessage() {
        status = "Push-уведомление подготовлено";
    }

    @Override
    public void send() {
        status = "Push отправлен пользователю " + userId + " (" + platform + ")";
    }

    @Override
    public String getStatus() {
        return status;
    }
}