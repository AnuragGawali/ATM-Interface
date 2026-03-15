import java.util.ArrayList;
import java.util.Scanner;

class ATM {

    double balance = 10000;
    ArrayList<String> history = new ArrayList<>();

    void deposit(double amount) {
        balance += amount;
        history.add("Deposited: " + amount);
        System.out.println("Amount deposited successfully.");
    }

    void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            history.add("Withdrawn: " + amount);
            System.out.println("Please collect your cash.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    void transfer(double amount, String account) {
        if (balance >= amount) {
            balance -= amount;
            history.add("Transferred " + amount + " to account " + account);
            System.out.println("Transfer successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String h : history) {
                System.out.println(h);
            }
        }
    }
}

public class ATMInterface {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM();

        int userId = 1234;
        int pin = 1111;

        System.out.print("Enter User ID: ");
        int id = sc.nextInt();

        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (id == userId && enteredPin == pin) {

            int choice;

            do {
                System.out.println("\n===== ATM MENU =====");
                System.out.println("1. Transaction History");
                System.out.println("2. Withdraw");
                System.out.println("3. Deposit");
                System.out.println("4. Transfer");
                System.out.println("5. Quit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        atm.showHistory();
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        double w = sc.nextDouble();
                        atm.withdraw(w);
                        break;

                    case 3:
                        System.out.print("Enter amount: ");
                        double d = sc.nextDouble();
                        atm.deposit(d);
                        break;

                    case 4:
                        System.out.print("Enter account number: ");
                        String acc = sc.next();
                        System.out.print("Enter amount: ");
                        double t = sc.nextDouble();
                        atm.transfer(t, acc);
                        break;

                    case 5:
                        System.out.println("Thank you for using ATM.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 5);

        } else {
            System.out.println("Invalid User ID or PIN.");
        }

        sc.close();
    }
}