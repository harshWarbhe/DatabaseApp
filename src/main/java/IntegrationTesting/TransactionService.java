package IntegrationTesting;

public class TransactionService {

    public boolean recoedTransaction(String type, double amount) {

        System.out.println("Transaction saved "+type+"\t"+amount);
        return true;

    }
}
