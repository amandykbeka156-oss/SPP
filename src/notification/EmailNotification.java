package notification;

public class EmailNotification implements INotification {

    private String email;
    private String subject;
    private String body;
    private String status;

    public EmailNotification() {
        this.email = "user@example.com";
        this.subject = "Уведомление";
        this.body = "Сообщение отправлено по Email";
    }

    @Override
    public void prepareMessage() {
        status = "Email подготовлен к отправке";
    }

    @Override
    public void send() {
        status = "Email успешно отправлен на " + email;
    }

    @Override
    public String getStatus() {
        return status;
    }
}