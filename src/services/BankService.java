package services;

import models.*;

import java.util.InputMismatchException;
import java.util.Scanner;

public class BankService {
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        Customer customer = new Customer("Refat", "C001");
        Account account1 = new Account("A001", customer);
        Account account2 = new Account("A002", new Customer("Masum", "C002"));

        while (true) {
            try {
                System.out.println("\n--- Bank Menu ---");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Transfer");
                System.out.println("5. Exit");
                System.out.print("Choose option: ");
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: ");
                        double dep = scanner.nextDouble();
                        if (dep <= 0) {
                            System.out.println("Amount must be positive.");
                        } else {
                            account1.deposit(dep);
                            new Transaction("Deposit", dep).printTransaction();
                        }
                        break;
                    case 2:
                        System.out.print("Enter amount to withdraw: ");
                        double wd = scanner.nextDouble();
                        if (wd <= 0) {
                            System.out.println("Amount must be positive.");
                        } else if (account1.withdraw(wd)) {
                            new Transaction("Withdraw", wd).printTransaction();
                        } else {
                            System.out.println("Insufficient balance!");
                        }
                        break;
                    case 3:
                        System.out.println("Balance: $" + account1.getBalance());
                        break;
                    case 4:
                        System.out.print("Enter amount to transfer to Masum: ");
                        double tf = scanner.nextDouble();
                        if (tf <= 0) {
                            System.out.println("Amount must be positive.");
                        } else if (account1.transfer(account2, tf)) {
                            new Transaction("Transfer", tf).printTransaction();
                        } else {
                            System.out.println("Transfer failed for Insufficient balance!");
                        }
                        break;
                    case 5:
                        System.out.println("Thank you for using the Bank System!");
                        return;
                    default:
                        System.out.println("Invalid option!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }
}