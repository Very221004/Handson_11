package latihan5_dip.good;

public class PaymentService {

    private CardValidator validator;
    private FraudDetector fraudChecker;
    private PaymentGateway gateway;
    private TransactionLogger logger;
    private NotificationSender notifier;

    public PaymentService(
            CardValidator validator,
            FraudDetector fraudChecker,
            PaymentGateway gateway,
            TransactionLogger logger,
            NotificationSender notifier
    ) {
        this.validator = validator;
        this.fraudChecker = fraudChecker;
        this.gateway = gateway;
        this.logger = logger;
        this.notifier = notifier;
    }

    public void processPayment(String card, int amount) {

        logger.log("Starting DIP-based payment process...");

        if (!validator.isValid(card)) {
            logger.log("Card invalid!");
            return;
        }

        if (!fraudChecker.checkFraud(card)) {
            logger.log("Fraud detected!");
            return;
        }

        gateway.pay(amount);
        notifier.send("Payment success!");
    }
}
