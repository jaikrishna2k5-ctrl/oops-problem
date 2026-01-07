import java.util.Scanner;
UP
class Payment {

    void pay(double amount) {
        System.out.println("Generic payment of amount: " + amount);
    }
}

class CreditCardPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}

class UPIPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}

public class PaymentSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter amount to pay: ");
        double amount = sc.nextDouble();

        Payment payment;

        if (choice == 1) {
            payment = new CreditCardPayment();
        } else if (choice == 2) {
            payment = new UPIPayment();
        } else {
            System.out.println("Invalid payment option");
            sc.close();
            return;
        }

        payment.pay(amount);
    }
}