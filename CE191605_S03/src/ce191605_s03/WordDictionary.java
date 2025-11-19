/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_s03;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Scanner;

/**
 * S03 - English – English Dictionary
 *
 * @author Tran Duc Toan - CE191605 25/05/2025
 */
public class WordDictionary {

    // HashMap to store words and their meanings
    HashMap<String, Word> dictionary = new HashMap<>();

    // Scanner object to read user input from console
    Scanner sc = new Scanner(System.in);

    /**
     * Reads the user's menu choice and handles invalid input
     *
     * @return an integer from 1 to 4, or -1 if input is invalid
     */
    public int getMenuChoice() {
        String input = sc.nextLine().trim(); // Read input and remove leading/trailing spaces

        if (input.isEmpty()) { // Check if input is empty
            System.out.println("Input cannot be empty.");
            return -1;
        }
        try {
            int choice = Integer.parseInt(input); // Try converting input to integer

            if (choice < 1 || choice > 4) { // Validate that input is in range 1-4
                System.out.println("Must be from 1 to 4.");
                return -1;
            }

            return choice; // Return valid menu choice
        } catch (NumberFormatException e) { // Handle non-numeric input
            System.out.println("Invalid input. Please enter a number.");
            return -1;
        }
    }

    /**
     * Saves a word and its meaning to two separate text files. The files are
     * named based on the first letter of the word. For example, if the word is
     * "Apple", it saves to: - a_index.txt (for the word) - a_meaning.txt (for
     * the meaning)
     *
     * @param word The vocabulary word to save
     * @param meaning The meaning of the word
     */
    public void saveWord(String word, String meaning) {
        // Convert the first letter of the word to lowercase
        char firstLetter = Character.toLowerCase(word.charAt(0));

        // Construct file names based on the first letter
        String indexFile = firstLetter + "_index.dat";     // Stores the word
        String meaningFile = firstLetter + "_meaning.dat"; // Stores the corresponding meaning

        // Use try-with-resources to automatically close writers
        try (
                PrintWriter indexWriter = new PrintWriter(new FileWriter(indexFile, true)); // Append to index file
                PrintWriter meaningWriter = new PrintWriter(new FileWriter(meaningFile, true)) // Append to meaning file
                ) {
            // Write the word and its meaning to their respective files
            indexWriter.println(word);
            meaningWriter.println(meaning);
        } catch (IOException e) {
            // Handle any I/O error that may occur
            System.out.println("Error saving word: " + e.getMessage());
        }
    }

    /**
     * Adds a new word to the dictionary with the first letter capitalized
     */
    public void addWord() {
        String word;
        while (true) {
            // Ask for a new word, capitalize the first letter
            word = readNonEmptyInput("Enter a new word: ");
            word = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();

            // Check if the word already exists in the dictionary
            if (dictionary.containsKey(word)) {
                System.out.println("This word already exists.");
            } else {
                break; // Word is unique, continue
            }
        }

        // Ask for the word's meaning
        String meaning = readNonEmptyInput("Meaning: ");

        // Add word and meaning to the dictionary
        dictionary.put(word, new Word(word, meaning));
        System.out.println("Word added successfully.");
        saveWord(word, meaning); //save all word and meaning follow the 1st letter
    }

    /**
     * Loads words and their meanings from indexed files (a_index.dat and
     * a_meaning.dat, ..., z_index.dat and z_meaning.dat), and stores them in
     * the dictionary map. Each word is capitalized (first letter uppercase),
     * and paired with its corresponding meaning. If either file for a letter is
     * missing, that letter is skipped. The method clears the existing
     * dictionary before loading.
     */
    public void loadWords() {
        dictionary.clear(); // Clear the current dictionary before loading new data

        for (char c = 'a'; c <= 'z'; c++) { // Loop through each letter from 'a' to 'z'
            String indexFile = c + "_index.dat";   // File containing the list of words (e.g., a_index.dat)
            String meaningFile = c + "_meaning.dat"; // File containing the meanings (e.g., a_meaning.dat)

            // Create File objects to check if both files exist
            File fileIndex = new File(indexFile);
            File fileMeaning = new File(meaningFile);
            if (!fileIndex.exists() || !fileMeaning.exists()) {
                continue; // Skip this letter if either file is missing
            }

            try (
                    // Open both files using BufferedReader (auto-closed by try-with-resources)
                    BufferedReader indexReader = new BufferedReader(new FileReader(indexFile));
                    BufferedReader meaningReader = new BufferedReader(new FileReader(meaningFile));) {
                String wordLine, meaningLine;

                // Read both files line by line in parallel, until one of them ends
                while ((wordLine = indexReader.readLine()) != null && (meaningLine = meaningReader.readLine()) != null) {
                    // Capitalize the first letter of the word, make the rest lowercase
                    String word = wordLine.substring(0, 1).toUpperCase() + wordLine.substring(1).toLowerCase();

                    // Keep the meaning as-is
                    String meaning = meaningLine;

                    // Add the word and its meaning to the dictionary (Map<String, Word>)
                    dictionary.put(word, new Word(word, meaning));
                }
            } catch (IOException e) {
                // If an error occurs while reading files, print an error message
                System.out.println("Error loading words for letter " + c + ": " + e.getMessage());
            }
        }

        System.out.println("Dictionary loaded successfully."); // Message when all words are loaded
    }

    /**
     * Edits the meaning of an existing word
     */
    public void editWord() {
        // Ask for the word to edit, capitalize first letter
        String word = readNonEmptyInput("Enter the word to edit: ");
        word = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();

        // Check if the word exists in the dictionary
        if (dictionary.containsKey(word)) {
            // Ask for new meaning and update
            String newMeaning = readNonEmptyInput("Meaning: ");
            dictionary.get(word).setMeaning(newMeaning);
            System.out.println("Word updated successfully.");
        } else {
            System.out.println("Word not found.");
        }
    }

    /**
     * Looks up and displays the meaning of a word
     */
    public void lookUpWord() {
        // Ask for the word to look up, capitalize first letter
        String word = readNonEmptyInput("Enter a word to look up: ");
        word = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();

        // Check if the word exists and print its meaning
        if (dictionary.containsKey(word)) {
            System.out.println("Meaning: " + dictionary.get(word).getMeaning());
        } else {
            System.out.println("Word not found.");
        }
    }

    /**
     * Reads a non-empty line of input from the user
     *
     * @param prompt Message to display to user
     * @return A trimmed non-empty string input
     */
    private String readNonEmptyInput(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt); // Display input prompt
            input = sc.nextLine().trim(); // Read input and trim spaces
            if (!input.isEmpty()) { // If input is not empty, return it
                return input;
            }
            System.out.println("Input cannot be empty. Please try again."); // Prompt again
        }
    }
}
