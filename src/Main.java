import com.bank.AccountDAO;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AccountDAO dao = new AccountDAO();

        int choice;

        do {
            System.out.println("\n====== BANK MENU ======");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. View All Accounts");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Type (Savings/Current): ");
                    String type = sc.nextLine();

                    System.out.print("Initial Deposit: ");
                    double dep = sc.nextDouble();

                    dao.createAccount(name, type, dep);
                    break;

                case 2:
                    System.out.print("Account Number: ");
                    String acc1 = sc.nextLine();

                    System.out.print("Amount: ");
                    double amt1 = sc.nextDouble();

                    dao.deposit(acc1, amt1);
                    break;

                case 3:
                    System.out.print("Account Number: ");
                    String acc2 = sc.nextLine();

                    System.out.print("Amount: ");
                    double amt2 = sc.nextDouble();

                    dao.withdraw(acc2, amt2);
                    break;

                case 4:
                    System.out.print("Account Number: ");
                    String acc3 = sc.nextLine();

                    dao.checkBalance(acc3);
                    break;

                case 5:
                    dao.viewAll();
                    break;

                case 0:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}