/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_s03;

import java.util.Scanner;

/**
 * S03 - English – English dictionary
 *
 * @author Tran Duc Toan - CE191605 25/05/2025
 */
public class CE191605_S03 {

    /**
     * @param args the command line arguments
     *
     * Main class to run the Dictionary application. Displays a menu and allows
     * the user to add, edit, or look up words.
     */
    public static void main(String[] args) {
        int choice; // Variable to store the user's menu choice

        // Create an instance of WordDictionary to manage word operations
        WordDictionary word = new WordDictionary();
        word.loadWords();

        // Repeat menu until the user chooses to exit
        do {
            // Display menu options
            System.out.println("\nMenu:");//menu header
            System.out.println("1. Create a new word");//create word
            System.out.println("2. Edit a word");//edit a word that the user choose
            System.out.println("3. Look up meaning");//find a word's meaning
            System.out.println("4. Exit");//exit
            System.out.print("Please choose menu (1–4): ");

            // Get and validate user's choice
            choice = word.getMenuChoice();

            // Perform action based on user's choice
            switch (choice) {
                case 1:
                    // Add a new word to the dictionary
                    word.addWord();
                    break;
                case 2:
                    // Edit the meaning of an existing word
                    word.editWord();
                    break;
                case 3:
                    // Look up the meaning of a word
                    word.lookUpWord();
                    break;
                case 4:
                    // Exit the program
                    System.out.println("Exiting program...");
                    System.out.println("Thank you for using our dictionary!");
                    break;
            }
        } while (choice != 4); // Continue until user selects "Exit"
    }
}
