/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_v01;

import java.util.*;

/**
 * V01 - Simulate ATM’s operation
 *
 * @author Tran Duc Toan - CE191605 10/6/20205
 */
import java.util.*;

/**
 * The AccountManager class handles all operations related to user accounts,
 * including registration, login, withdrawal, money transfer, and managing
 * account data with a file service.
 */
import java.util.*; // Import all utility classes like List, Scanner

/**
 * AccountManager class handles registration, login, withdrawal, and transfer
 * operations for ATM accounts.
 */
public class AccountManager {

    private List<Account> accounts; // List to store all accounts
    private FileService fileService; // FileService handles file operations
    private Scanner scanner; // Scanner for reading user input
    private Account currentAccount; // Currently logged-in account

    /**
     * Constructor initializes file service, loads accounts, and sets up input
     * scanner.
     */
    public AccountManager() {
        fileService = new FileService(); // Create FileService instance
        accounts = fileService.loadAccounts(); // Load accounts from file
        scanner = new Scanner(System.in); // Initialize Scanner
        currentAccount = null; // No user is logged in initially
    }

    /**
     * Method to register a new account.
     */
    public void registerAccount() {
        String id; // Variable to store input ID
        while (true) {
            System.out.print("Enter ID (14 digits): "); // Prompt for ID
            id = scanner.nextLine().trim(); // Read and trim input
            if (id.isEmpty()) { // Check if ID is empty
                System.out.println("ID can not be empty"); // Print error
                continue; // Prompt again
            } else if (!id.matches("\\d{14}")) { // Check if ID has exactly 14 digits
                System.out.println("ID must be exactly 14 digits."); // Print error
                continue; // Prompt again
            }
            boolean exists = false; // Flag to check if ID already exists
            for (Account acc : accounts) { // Loop through existing accounts
                if (acc.getId().equals(id)) { // If ID matches an existing account
                    System.out.println("Account ID already exists. Please enter a different ID."); // Print error
                    exists = true; // Set flag
                    break; // Exit loop
                }
            }
            if (!exists) { // If ID is unique
                break; // Exit loop
            }
        }

        String pin; // Variable to store PIN
        while (true) {
            System.out.print("Enter PIN (6 digits): "); // Prompt for PIN
            pin = scanner.nextLine().trim(); // Read and trim input
            if (pin.isEmpty()) { // Check if PIN is empty
                System.out.println("PIN can not be empty"); // Print error
                continue; // Prompt again
            } else if (!pin.matches("\\d{6}")) { // Check if PIN has exactly 6 digits
                System.out.println("PIN must be exactly 6 digits."); // Print error
                continue; // Prompt again
            }
            break; // Exit loop if PIN is valid
        }

        String name; // Variable to store name
        while (true) {
            System.out.print("Enter Name: "); // Prompt for name
            name = scanner.nextLine().trim(); // Read and trim input
            if (name.isEmpty()) { // Check if name is empty
                System.out.println("Name can not be empty"); // Print error
                continue; // Prompt again
            } else if (!name.matches("[a-zA-Z ]+")) { // Check if name contains only letters and spaces
                System.out.println("Name must be upper or lower case words."); // Print error
                continue; // Prompt again
            }
            name = capitalizeName(name); // Capitalize name properly
            break; // Exit loop
        }

        double balance; // Variable to store balance
        while (true) {
            System.out.print("Enter Balance: "); // Prompt for balance
            String balanceStr = scanner.nextLine().trim(); // Read and trim input
            if (balanceStr.isEmpty()) { // Check if empty
                System.out.println("Balance can not be empty"); // Print error
                continue; // Prompt again
            }
            try {
                balance = Double.parseDouble(balanceStr); // Convert to double
                if (balance < 0) { // Check if negative
                    System.out.println("Balance cannot be negative."); // Print error
                    continue; // Prompt again
                }
                break; // Exit loop if valid
            } catch (NumberFormatException e) { // Catch conversion error
                System.out.println("Invalid balance format. Please enter a valid number."); // Print error
            }
        }

        String currency; // Variable to store currency
        while (true) {
            System.out.print("Enter Currency (e.g., USD, YEN, VND): "); // Prompt for currency
            currency = scanner.nextLine().trim(); // Read and trim input
            if (currency.isEmpty()) { // Check if empty
                System.out.println("Currency cannot be empty."); // Print error
                continue; // Prompt again
            } else if (!currency.equalsIgnoreCase("USD") && !currency.equalsIgnoreCase("VND") && !currency.equalsIgnoreCase("YEN")) { // Validate currency
                System.out.println("Currency must be following these format: VND, YEN, USD"); // Print error
                continue; // Prompt again
            }
            break; // Valid currency
        }

        Account newAcc = new Account(id, pin, name, balance, currency.toUpperCase()); // Create new account
        accounts.add(newAcc); // Add account to list
        fileService.saveAccounts(accounts); // Save to file
        System.out.println("Account registered successfully."); // Confirmation
    }

    /**
     * Logs a user in if ID and PIN match an existing account.
     */
    public void login() {
        while (true) { // Loop until successful login
            System.out.print("Enter ID: "); // Prompt for ID
            String id = scanner.nextLine(); // Read input
            System.out.print("Enter PIN: "); // Prompt for PIN
            String pin = scanner.nextLine(); // Read input
            boolean found = false; // Flag for match
            for (Account acc : accounts) { // Loop through accounts
                if (acc.getId().equals(id) && acc.getPin().equals(pin)) { // Check credentials
                    currentAccount = acc; // Set current account
                    System.out.println("Welcome, " + acc.getName() + "."); // Greet user
                    found = true; // Mark found
                    break; // Exit loop
                }
            }
            if (found) { // If login successful
                break; // Exit loop
            } else {
                System.out.println("Login failed, please try again."); // Prompt again
            }
        }
    }

    /**
     * Withdraws money from the logged-in user's account.
     */
    public void withdrawMoney() {
        if (currentAccount == null) { // Check login
            System.out.println("Please login first.");
            return;
        }
        System.out.println("Welcome, " + currentAccount.getName() + "."); // Greet user
        System.out.print("How much money do you want to withdraw? (now balance: " + currentAccount.getBalance() + ")"); // Prompt amount

        double amount; // Amount to withdraw
        try {
            amount = Double.parseDouble(scanner.nextLine()); // Read and convert
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount."); // Invalid input
            return;
        }

        if (amount > currentAccount.getBalance()) { // Check funds
            System.out.println("Insufficient balance.");
            return;
        }

        currentAccount.setBalance(currentAccount.getBalance() - amount); // Deduct amount
        fileService.saveAccounts(accounts); // Save updated accounts
        fileService.logTransaction(currentAccount.getId() + " | Withdraw | " + amount + " " + currentAccount.getCurrency()); // Log transaction
        System.out.println("Withdrawal successful."); // Confirm
    }

    /**
     * Transfers money from the logged-in user to another account.
     */
    public void transferMoney() {
        if (currentAccount == null) { // Check login
            System.out.println("Please login first.");
            return;
        }

        System.out.println("Welcome, " + currentAccount.getName() + "."); // Greet user
        System.out.print("How much money do you want to transfer? (now balance: " + currentAccount.getBalance() + ")"); // Prompt amount

        double amount; // Amount to transfer
        try {
            amount = Double.parseDouble(scanner.nextLine()); // Read and convert
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount."); // Invalid input
            return;
        }

        if (amount > currentAccount.getBalance()) { // Check balance
            System.out.println("Insufficient funds.");
            return;
        }

        System.out.print("Enter target account ID: "); // Prompt for target ID
        String targetId = scanner.nextLine().trim(); // Read and trim input
        Account to = null; // Recipient account
        for (Account acc : accounts) { // Search for target account
            if (acc.getId().equals(targetId)) {
                to = acc; // Match found
                break;
            }
        }

        if (to == null) { // If not found
            System.out.println("Target account not found.");
            return;
        }

        currentAccount.setBalance(currentAccount.getBalance() - amount); // Deduct sender
        to.setBalance(to.getBalance() + amount); // Credit recipient
        fileService.saveAccounts(accounts); // Save accounts
        fileService.logTransaction(currentAccount.getId() + " | Transfer | " + amount + " " + currentAccount.getCurrency() + " | To: " + to.getId()); // Log transaction
        System.out.println("Transfer successful."); // Confirm
    }

    
    /**
     * Capitalizes the first letter of each word in a name.
     */
    private String capitalizeName(String input) {
        String[] words = input.trim().toLowerCase().split("\\s+"); // Split input into words
        StringBuilder capitalized = new StringBuilder(); // Builder for result
        for (String word : words) { // Loop through words
            if (!word.isEmpty()) {
                capitalized.append(Character.toUpperCase(word.charAt(0))); // Capitalize first letter
                if (word.length() > 1) {
                    capitalized.append(word.substring(1)); // Append remaining letters
                }
                capitalized.append(" "); // Add space
            }
        }
        return capitalized.toString().trim(); // Return final name
    }
}
