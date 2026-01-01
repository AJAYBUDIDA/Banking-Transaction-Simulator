import java.util.Scanner;

public class MainApp {
private static Account authenticateAccount(Scanner sc, BankService bankService) {
    System.out.print("Enter Account Number: ");
    int accNo = sc.nextInt();
    sc.nextLine();

    Account account = bankService.getAccount(accNo);
    if (account == null) {
        System.out.println("Account not found!");
        return null;
    }

    System.out.print("Enter password: ");
    String pwd = sc.nextLine();

    if (!account.validatePassword(pwd)) {
        System.out.println("Invalid password!");
        return null;
    }

    return account;
}

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService bankService = new BankService();
        Account account = null;

        while (true) {
            System.out.println("\n---- Banking Transaction Simulator ----");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                      System.out.print("Enter account holder name: ");
                      sc.nextLine();
                    String name = sc.nextLine();

                System.out.print("Set account password: ");
                String password = sc.nextLine();

                 account = bankService.createAccount(name, password);
                 System.out.println("Account created successfully!");
                 System.out.println("Account Number: " + account.getAccountNumber());
                  break;


                
                 case 2:
    Account depAcc = authenticateAccount(sc, bankService);
    if (depAcc == null) break;

    System.out.print("Enter amount to deposit: ");
    double depAmt = sc.nextDouble();
    bankService.deposit(depAcc, depAmt);
    break;

    
   



                    case 3:
    Account wAcc = authenticateAccount(sc, bankService);
    if (wAcc == null) break;

    System.out.print("Enter amount to withdraw: ");
    double wAmt = sc.nextDouble();
    bankService.withdraw(wAcc, wAmt);
    break;




                    case 4:
    Account balAcc = authenticateAccount(sc, bankService);
    if (balAcc == null) break;

    bankService.printBalance(balAcc);
    break;


                    case 5:
    Account histAcc = authenticateAccount(sc, bankService);
    if (histAcc == null) break;

    bankService.printTransactions(histAcc);
    break;

                    case 6:
                        System.out.println("Thank you for using banking system!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
