package latihan5_dip;

import latihan5_dip.bad.PaymentService;
import latihan5_dip.good.*;

public class        DIPPractice {
    public static void main(String[] args) {

        System.out.println("===== BAD VERSION (melanggar DIP) =====");
        latihan5_dip.bad.PaymentService badService =
                new PaymentService();
        badService.processPayment("4111111111111111", 100000);


        System.out.println("\n===== GOOD VERSION (mengikuti DIP) =====");
        latihan5_dip.good.PaymentService goodService =
                new latihan5_dip.good.PaymentService(
                        new LuhnCardValidator(),
                        new RuleBasedFraudDetector(),
                        new StripePaymentGateway(),
                        new DatabaseTransactionLogger(),
                        new EmailNotificationSender()
                );

        goodService.processPayment("4111111111111111", 100000);
    }
}
