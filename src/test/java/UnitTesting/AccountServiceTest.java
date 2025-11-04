package UnitTesting;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AccountServiceTest {

    @Test
    void testaddFunds(){
        AccountService service = new AccountService();
        double amount = service.addFunds(3000);
        assertEquals(3000,amount);

    }

    @Test
    void testgetBalance(){
        AccountService service = new AccountService();
        assertThrows(IllegalArgumentException.class , ()-> service.addFunds(-10));
    }

}
