package Integration;

import IntegrationTesting.TransactionService;
import UnitTesting.AccountService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class BankingApplicationTest {

    @Test
    void testDepositTransactionIntegration(){

        AccountService account = new AccountService();
        TransactionService txn  = new TransactionService();

        double balance = account.addFunds(3000);
        boolean recorded = txn.recoedTransaction("Deposit transaction", balance);

        assertTrue(recorded);
        assertEquals(3000, balance);



    }
}
