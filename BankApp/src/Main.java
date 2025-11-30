import java.util.Scanner;
import dao.AccountDAO;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AccountDAO dao = new AccountDAO();
        int choice;

        do {
            System.out.println("\n=== Banking System Menu ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();
                    dao.createAccount(name, balance);
                    break;
                case 2:
                    System.out.print("Enter Account ID: ");
                    int accIdDeposit = sc.nextInt();
                    System.out.print("Enter Amount to Deposit: ");
                    double depAmount = sc.nextDouble();
                    dao.deposit(accIdDeposit, depAmount);
                    break;
                case 3:
                    System.out.print("Enter Account ID: ");
                    int accIdWithdraw = sc.nextInt();
                    System.out.print("Enter Amount to Withdraw: ");
                    double witAmount = sc.nextDouble();
                    dao.withdraw(accIdWithdraw, witAmount);
                    break;
                case 4:
                    System.out.print("Enter Account ID: ");
                    int accIdCheck = sc.nextInt();
                    dao.checkBalance(accIdCheck);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice != 5);

        sc.close();
    }
}
