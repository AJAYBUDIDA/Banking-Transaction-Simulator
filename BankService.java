import java.util.HashMap;

public class BankService {

    private HashMap<Integer, Account> accounts;
    private static int accountCounter = 1001;

    // ✅ Constructor
    public BankService() {
        accounts = FileUtil.loadAccounts();

        if (!accounts.isEmpty()) {
            accountCounter = accounts.keySet()
                                     .stream()
                                     .max(Integer::compare)
                                     .get() + 1;
        }
    }

    // Create Account
    public Account createAccount(String name, String password) {
        int accNo = accountCounter++;
        Account account = new Account(accNo, name, password);
        accounts.put(accNo, account);
        FileUtil.saveAccounts(accounts);
        return account;
    }

    public Account getAccount(int accNo) {
        return accounts.get(accNo);
    }

    public void deposit(Account acc, double amount) {
        acc.deposit(amount);
        FileUtil.saveAccounts(accounts);
        System.out.println("Deposit successful.");
    }

    public void withdraw(Account acc, double amount) {
        if (acc.getBalance() < amount) {
            System.out.println("Insufficient balance.");
            return;
        }
        acc.withdraw(amount);
        FileUtil.saveAccounts(accounts);
        System.out.println("Withdrawal successful.");
    }

    public void printBalance(Account acc) {
        System.out.println("Current Balance: Rs." + acc.getBalance());
    }

    public void printTransactions(Account acc) {
        if (acc.getTransactions().isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        acc.getTransactions().forEach(System.out::println);
    }
}
