import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {
    private int accountNumber;
    private String accountHolder;
    private double balance;

    BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<BankAccount> accounts = new ArrayList<>();

        while (true) {

            System.out.println("\n===== Bank Account System =====");
            System.out.println("1. Create Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    accounts.add(new BankAccount(accNo, name, balance));

                    System.out.println("Account Created Successfully!");
                    break;

                case 2:
                    if (accounts.isEmpty()) {
                        System.out.println("No Accounts Found.");
                    } else {
                        for (BankAccount acc : accounts) {
                            acc.display();
                            System.out.println("----------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    int depositAcc = sc.nextInt();

                    boolean deposited = false;

                    for (BankAccount acc : accounts) {
                        if (acc.getAccountNumber() == depositAcc) {

                            System.out.print("Enter Amount: ");
                            double amount = sc.nextDouble();

                            acc.deposit(amount);

                            System.out.println("Money Deposited Successfully!");
                            deposited = true;
                            break;
                        }
                    }

                    if (!deposited) {
                        System.out.println("Account Not Found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    int withdrawAcc = sc.nextInt();

                    boolean withdrawn = false;

                    for (BankAccount acc : accounts) {
                        if (acc.getAccountNumber() == withdrawAcc) {

                            System.out.print("Enter Amount: ");
                            double amount = sc.nextDouble();

                            if (acc.withdraw(amount)) {
                                System.out.println("Withdrawal Successful!");
                            } else {
                                System.out.println("Insufficient Balance!");
                            }

                            withdrawn = true;
                            break;
                        }
                    }

                    if (!withdrawn) {
                        System.out.println("Account Not Found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    int checkAcc = sc.nextInt();

                    boolean found = false;

                    for (BankAccount acc : accounts) {
                        if (acc.getAccountNumber() == checkAcc) {

                            System.out.println("Current Balance: " + acc.getBalance());
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Account Not Found.");
                    }
                    break;

                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
