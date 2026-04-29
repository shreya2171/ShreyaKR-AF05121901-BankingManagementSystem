package bank_project;

import java.util.Scanner;

public class BankService {
    AccountDAO dao = new AccountDAO();
    Scanner sc = new Scanner(System.in);

    public void menu() throws Exception {
        while (true) {
            System.out.println("\n1.Create Account\n2.View Accounts\n3.Deposit\n4.Withdraw\n5.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Initial Balance: ");
                    double bal = sc.nextDouble();
                    System.out.print("Type: ");
                    String type = sc.next();
                    dao.createAccount(new Account(name, bal, type));
                    break;

                case 2:
                    dao.viewAccounts();
                    break;

                case 3:
                    System.out.print("Account ID: ");
                    int id1 = sc.nextInt();
                    System.out.print("Amount: ");
                    double amt1 = sc.nextDouble();
                    dao.deposit(id1, amt1);
                    break;

                case 4:
                    System.out.print("Account ID: ");
                    int id2 = sc.nextInt();
                    System.out.print("Amount: ");
                    double amt2 = sc.nextDouble();
                    dao.withdraw(id2, amt2);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}
