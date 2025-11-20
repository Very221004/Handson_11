package latihan5_dip.good;

public class RuleBasedFraudDetector implements FraudDetector {

    @Override
    public boolean checkFraud(String card) {
        System.out.println("[GOOD] Checking fraud using rule-based system...");
        return !card.startsWith("9999");
    }
}
