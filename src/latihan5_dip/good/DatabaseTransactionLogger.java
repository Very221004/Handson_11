package latihan5_dip.good;

public class DatabaseTransactionLogger implements TransactionLogger {

    @Override
    public void log(String msg) {
        System.out.println("[GOOD-LOG] " + msg);
    }
}
