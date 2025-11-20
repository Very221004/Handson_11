package latihan5_dip.good;

public class LuhnCardValidator implements CardValidator {

    @Override
    public boolean isValid(String cardNumber) {
        System.out.println("[GOOD] Validating card using Luhn Algorithm...");
        return cardNumber.length() == 16; // simplified
    }
}
