package UnitTesting;

public class AccountService {
    private double balance =0;

    public double addFunds(double balance){
        if (balance <= 0){
            throw new IllegalArgumentException("Balance must be greater than 0");
        }
        this.balance = balance;
        return balance;
    }

    public double getBalance() {
        return balance;
    }



}
