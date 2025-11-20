package latihan5_dip.good;

public class StripePaymentGateway implements PaymentGateway {

    @Override
    public void pay(int amount) {
        System.out.println("[GOOD] Stripe processed payment: Rp " + amount);
    }
}