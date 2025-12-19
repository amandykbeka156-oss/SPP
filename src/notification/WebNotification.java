package notification;

public class WebNotification implements INotification {

    private String browser;
    private String status;

    public WebNotification() {
        this.browser = "Chrome";
    }

    @Override
    public void prepareMessage() {
        status = "Web-уведомление подготовлено";
    }

    @Override
    public void send() {
        status = "Web-уведомление отображено в браузере " + browser;
    }

    @Override
    public String getStatus() {
        return status;
    }
}