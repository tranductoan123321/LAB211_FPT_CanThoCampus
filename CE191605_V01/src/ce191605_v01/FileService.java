/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_v01;

import java.io.*;
import java.util.*;

/**
 * V01 - Simulate ATM’s operation
 * 
 * @author Tran Duc Toan - CE191605 10/6/20205
 */
public class FileService {
    
    // File path where account information is stored
    private final String accountFile = "data/accounts.txt";

    // File path where transaction logs are stored
    private final String transactionFile = "data/transactions.txt";

    /**
     * Loads account data from the accounts.txt file into a list of Account objects.
     * 
     * @return List<Account> - list of all loaded accounts
     */
    public List<Account> loadAccounts() {
        List<Account> list = new ArrayList<>(); // Create empty list to hold accounts

        // Try-with-resources to automatically close the file reader
        try (BufferedReader br = new BufferedReader(new FileReader(accountFile))) {
            String line;

            // Read file line by line
            while ((line = br.readLine()) != null) {
                // Split the line into parts using delimiter "|"
                String[] parts = line.split("\\|", -1);

                // Ensure the line has exactly 5 parts (ID, PIN, Name, Balance, Currency)
                if (parts.length == 5) {
                    String id = parts[0].trim();           // Account ID
                    String pin = parts[1].trim();          // PIN
                    String name = parts[2].trim();         // Name
                    double balance = Double.parseDouble(parts[3].trim()); // Parse balance
                    String currency = parts[4].trim();     // Currency

                    // Create a new Account object and add it to the list
                    list.add(new Account(id, pin, name, balance, currency));
                }
            }
        } catch (IOException e) {
            // If reading file fails, print error message
            System.out.println("Failed to load accounts: " + e.getMessage());
        }

        // Return the list of loaded accounts
        return list;
    }

    /**
     * Saves the list of accounts to the accounts.txt file.
     * 
     * @param accounts - list of accounts to be saved
     */
    public void saveAccounts(List<Account> accounts) {
        // Try-with-resources to automatically close the writer
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(accountFile))) {
            for (Account acc : accounts) {
                bw.write(acc.toString()); // Write each account's string representation
                bw.newLine();             // Add a new line after each account
            }
        } catch (IOException e) {
            // If writing file fails, print error message
            System.out.println("Failed to save accounts: " + e.getMessage());
        }
    }

    /**
     * Logs a transaction into the transactions.txt file by appending a new line.
     * 
     * @param info - transaction information string
     */
    public void logTransaction(String info) {
        // Append mode is true, so previous logs won't be overwritten
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(transactionFile, true))) {
            bw.write(info);   // Write the transaction info
            bw.newLine();     // Add newline for next transaction
        } catch (IOException e) {
            // If writing transaction fails, print error message
            System.out.println("Failed to write transaction: " + e.getMessage());
        }
    }
}
