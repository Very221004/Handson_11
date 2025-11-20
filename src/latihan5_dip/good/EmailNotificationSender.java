package latihan5_dip.good;

public class EmailNotificationSender implements NotificationSender {

    @Override
    public void send(String msg) {
        System.out.println("[GOOD-EMAIL] " + msg);
    }
}
