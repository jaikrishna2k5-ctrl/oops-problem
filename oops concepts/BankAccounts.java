import java.util.Scanner;

class BankAccount {

    int accountNumber;
    double balance;

    BankAccount() {
        accountNumber = 1000;   
        balance = 0.0;          
    }

    BankAccount(int accNo, double initialBalance) {
        accountNumber = accNo;
        balance = initialBalance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful");
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    void displayAccount() {
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Balance        : " + balance);
        System.out.println("---------------------------");
    }
}

public class BankAccountSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Account Creation Type:");
        System.out.println("1. Default Account");
        System.out.println("2. Custom Account");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        BankAccount account;

        if (choice == 1) {
            account = new BankAccount(); 
        } else if (choice == 2) {
            System.out.print("Enter Account Number: ");
            int accNo = sc.nextInt();

            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();

            account = new BankAccount(accNo, balance);
        } else {
            System.out.println("Invalid choice");
            sc.close();
            return;
        }

        System.out.println("\n--- Account Created ---");
        account.displayAccount();

        System.out.print("Enter amount to deposit: ");
        double depositAmount = sc.nextDouble();
        account.deposit(depositAmount);

        System.out.print("Enter amount to withdraw: ");
        double withdrawAmount = sc.nextDouble();
        account.withdraw(withdrawAmount);

        System.out.println("\n--- Final Account Details ---");
        account.displayAccount();
    }
}