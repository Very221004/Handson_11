package latihan5_dip.bad;

public class CardValidator {
    public boolean isValid(String cardNumber) {
        System.out.println("[BAD] Validating card using simple rule...");
        return cardNumber.length() == 16;
    }
}
