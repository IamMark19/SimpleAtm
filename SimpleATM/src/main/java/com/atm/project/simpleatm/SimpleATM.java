package com.atm.project.simpleatm;

import java.util.Scanner;

/**
 * Console-based ATM simulation.
 * Supports login via PIN, and basic operations: view balance, deposit, withdraw.
 */
public class SimpleATM {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create a new bank account with initial balance $1000 and PIN 1234
        BankAccount account = new BankAccount(1000.0, 1234);

        // Prompt user for PIN
        System.out.print("Enter your 4-digit PIN: ");
        int enteredPin = scanner.nextInt();

        // Verify the entered PIN
        if (!account.verifyPin(enteredPin)) {
            System.out.println("Incorrect PIN. Access denied.");
            return; // Exit the program if PIN is incorrect
        }

        int option;

        // Show menu in a loop until user chooses to exit
        do {
            System.out.println("\n===== ATM Menu =====");
            System.out.println("1. View Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    // Display current balance
                    System.out.println("Balance: $" + account.getBalance());
                    break;

                case 2:
                    // Prompt and process deposit
                    System.out.print("Enter deposit amount: ");
                    double deposit = scanner.nextDouble();
                    if (account.deposit(deposit)) {
                        System.out.println("Deposited: $" + deposit);
                    } else {
                        System.out.println("Invalid deposit amount.");
                    }
                    break;

                case 3:
                    // Prompt and process withdrawal
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = scanner.nextDouble();
                    if (account.withdraw(withdraw)) {
                        System.out.println("Withdrew: $" + withdraw);
                    } else {
                        System.out.println("Insufficient funds or invalid amount.");
                    }
                    break;

                case 4:
                    // Exit option
                    System.out.println("Thank you for using the ATM!");
                    break;

                default:
                    // Invalid menu option
                    System.out.println("Invalid option.");
            }

        } while (option != 4); // Repeat until user chooses to exit
    }
}
