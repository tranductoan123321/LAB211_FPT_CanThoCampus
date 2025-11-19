/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_s12;

import java.util.Scanner;

/**
 * S12 - Convert binary, octal and hexadecimal to decimal
 *
 * @author Tran Duc Toan - CE191605 7/6/2025
 */
public class CE191605_S12 {

    /**
     * S08 - Main method to run the program
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a Scanner object for user input
        int choice = 0; // Variable to store the user's menu choice

        // Loop to display the menu until the user chooses to exit (choice == 4)
        do {
            // Display menu options
            System.out.println("\n1. Convert binary number to decimal number");
            System.out.println("2. Convert octal number to decimal number");
            System.out.println("3. Convert hexadecimal number to decimal number");
            System.out.println("4. Exit");
            System.out.print("Please choose number (1 – 4): ");

            String input = scanner.nextLine().trim(); // Read user input and remove leading/trailing whitespace

            // Check if input is empty or not a number
            if (input.isEmpty() || !Converter.isNumeric(input)) {
                System.out.println("Invalid input. Please enter a number from 1 to 4.");
                continue; // Skip to next iteration to ask again
            }

            choice = Integer.parseInt(input); // Convert valid string input to integer

            // Handle user choice using switch-case
            switch (choice) {
                case 1:
                    Converter.handleBinary(scanner); // Handle binary to decimal conversion
                    break;
                case 2:
                    Converter.handleOctal(scanner); // Handle octal to decimal conversion
                    break;
                case 3:
                    Converter.handleHex(scanner); // Handle hexadecimal to decimal conversion
                    break;
                case 4:
                    System.out.println("Exiting program..."); // Exit message
                    break;
                default:
                    System.out.println("Invalid choice. Please select from 1 to 4."); // Handle unexpected numbers
            }

        } while (choice != 4); // Repeat menu until user chooses option 4

        scanner.close(); // Close scanner to free system resources
    }

}
