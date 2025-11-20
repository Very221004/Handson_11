package latihan5_dip.bad;

public class PaymentService {

    private CardValidator validator = new CardValidator();
    private FraudDetector fraud = new FraudDetector();
    private PaymentGateway gateway = new PaymentGateway();
    private TransactionLogger logger = new TransactionLogger();
    private NotificationSender notifier = new NotificationSender();

    public void processPayment(String card, int amount) {

        logger.log("Starting payment process...");

        if (!validator.isValid(card)) {
            logger.log("Card invalid!");
            return;
        }

        if (!fraud.checkFraud(card)) {
            logger.log("Fraud detected!");
            return;
        }

        gateway.pay(amount);
        notifier.send("Payment success!");
    }
}
