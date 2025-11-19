/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_v01;

import java.util.Scanner;

/**
 * V01 - Simulate ATM’s operation
 * 
 * @author Tran Duc Toan - CE191605 10/6/20205
 */
import java.util.Scanner;

/**
 * The ATM class represents the main entry point of the ATM system.
 * It provides a console-based menu for users to login, register,
 * withdraw money, transfer money, or exit the system.
 */
public class ATM {

    // Scanner for reading user input from the console
    private Scanner scanner;

    // Manages all account-related operations such as login, registration, etc.
    private AccountManager accountManager;

    /**
     * Constructor for ATM.
     * Initializes the scanner and the account manager.
     */
    public ATM() {
        scanner = new Scanner(System.in);              // Initialize input scanner
        accountManager = new AccountManager();         // Create account manager object
    }

    /**
     * Starts the ATM system.
     * Displays a menu in a loop to allow users to choose actions until they exit.
     */
    public void start() {
        while (true) {
            // Display the main menu
            System.out.println("\n1. Login");
            System.out.println("2. Register Account");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            // Read the user's menu choice
            String choice = scanner.nextLine();

            // Perform actions based on user's choice
            switch (choice) {
                case "1":
                    // User chooses to log in
                    accountManager.login();
                    break;
                case "2":
                    // User chooses to register a new account
                    accountManager.registerAccount();
                    break;
                case "3":
                    // User chooses to withdraw money
                    accountManager.withdrawMoney();
                    break;
                case "4":
                    // User chooses to transfer money
                    accountManager.transferMoney();
                    break;
                case "5":
                    // User chooses to exit the system
                    System.out.println("Goodbye!");
                    return;
                default:
                    // Invalid choice entered
                    System.out.println("Invalid choice!");
            }
        }
    }
}
