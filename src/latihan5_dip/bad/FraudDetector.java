package latihan5_dip.bad;

public class FraudDetector {
    public boolean checkFraud(String cardNumber) {
        System.out.println("[BAD] Checking fraud using basic method...");
        return !cardNumber.startsWith("0000");
    }
}
