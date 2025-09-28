package src;

import java.util.ArrayList;

public class BankSystem {
    private ArrayList<Account> accounts;
    private ArrayList<Transaction> transactions;

    public BankSystem() {
        accounts = new ArrayList<>();
        transactions = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public Account findAccount(int acctNum) {
        for (Account acct : accounts) {
            if (acct.getAccountNumber() == acctNum) {
                return acct;
            }
        }
        return null; // Not found
    }

    public void recordTransaction(Transaction tx) {
        transactions.add(tx);
    }

    public ArrayList<Transaction> listTransactions(int acctNum) {
        ArrayList<Transaction> result = new ArrayList<>();
        for (Transaction tx : transactions) {
            if (tx.getAccountNumber() == acctNum) {
                result.add(tx);
            }
        }
        return result;
    }
}
