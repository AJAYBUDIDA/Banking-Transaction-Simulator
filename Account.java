import java.io.Serializable;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class Account implements Serializable {

    private static final long serialVersionUID = 1L;

    private int accountNumber;
    private String holderName;
    private String password;
    private double balance;
    private ArrayList<Transaction> transactions;

    public Account(int accountNumber, String holderName, String password) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.password = password;
        this.balance = 0.0;
        this.transactions = new ArrayList<>();
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public boolean validatePassword(String pwd) {
        return password.equals(pwd);
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(
            new Transaction("DEPOSIT", amount, LocalDateTime.now())
        );
    }

    public void withdraw(double amount) {
        balance -= amount;
        transactions.add(
            new Transaction("WITHDRAW", amount, LocalDateTime.now())
        );
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }
}
