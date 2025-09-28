package src;

import java.time.LocalDateTime;

public class Transaction {
    private int transactionID;
    private String type; // deposit or withdrawal
    private double amount;
    private LocalDateTime date;
    private int accountNumber;

    public Transaction(int transactionID, String type, double amount, int accountNumber) {
        this.transactionID = transactionID;
        this.type = type;
        this.amount = amount;
        this.accountNumber = accountNumber;
        this.date = LocalDateTime.now();
    }

    public int getTransactionID() {
        return transactionID;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "ID=" + transactionID +
                ", Type='" + type + '\'' +
                ", Amount=" + amount +
                ", Date=" + date +
                ", Account=" + accountNumber +
                '}';
    }
}
