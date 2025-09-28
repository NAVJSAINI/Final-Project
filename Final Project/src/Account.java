package src;

// Account.java
public abstract class Account {
    private String accountHolderName;
    private int accountNumber;
    private double balance;

    // Constructor
    public Account(String accountHolderName, int accountNumber, double balance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Abstract method (must be implemented by subclasses like CheckingAccount)
    public abstract void withdraw(double amount);

    // Getter for account holder name
    public String getAccountHolderName() {
        return accountHolderName;
    }

    // ✅ Getter for account number (this fixes your error)
    public int getAccountNumber() {
        return accountNumber;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Setter for balance (protected so only child classes can update it safely)
    protected void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "Holder='" + accountHolderName + '\'' +
                ", Number=" + accountNumber +
                ", Balance=" + balance +
                '}';
    }
}
