package notification;

public class SMSNotification implements INotification {

    private String phoneNumber;
    private String message;
    private String status;

    public SMSNotification() {
        this.phoneNumber = "+77000000000";
        this.message = "SMS уведомление";
    }

    @Override
    public void prepareMessage() {
        status = "SMS подготовлено";
    }

    @Override
    public void send() {
        status = "SMS отправлено на номер " + phoneNumber;
    }

    @Override
    public String getStatus() {
        return status;
    }
}
