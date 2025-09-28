package src;

public class CheckingAccount extends Account {

    public CheckingAccount(String accountHolderName, int accountNumber, double balance) {
        super(accountHolderName, accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= getBalance()) {
            setBalance(getBalance() - amount);
        } else {
            System.out.println("Withdrawal denied. Insufficient funds.");
        }
    }
}
