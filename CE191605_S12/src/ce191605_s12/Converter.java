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
public class Converter {

    /**
     * Check if a string consists of only digits (0-9).
     *
     * @param str the string to check
     * @return true if numeric, false otherwise
     */
    public static boolean isNumeric(String str) {
        return str.matches("\\d+"); // Matches one or more digits
    }

    /**
     * Handle conversion from binary to decimal. Repeats until valid input is
     * entered.
     */
    public static void handleBinary(Scanner scanner) {
        while (true) {
            System.out.print("Enter binary number: ");
            String binary = scanner.nextLine().trim(); // Read and trim input

            if (binary.isEmpty()) {
                System.out.println("Error: No input provided."); // Empty input
            } else if (!binary.matches("[01]+")) {
                System.out.println("Invalid binary number. Please enter only 0 or 1."); // Invalid binary
            } else {
                // Valid input, perform conversion and break the loop
                System.out.println("Decimal number is: " + binaryToDecimal(binary));
                break;
            }
        }
    }

    /**
     * Handle conversion from octal to decimal. Repeats until valid input is
     * entered.
     */
    public static void handleOctal(Scanner scanner) {
        while (true) {
            System.out.print("Enter octal number: ");
            String octal = scanner.nextLine().trim(); // Read and trim input

            if (octal.isEmpty()) {
                System.out.println("Error: No input provided."); // Empty input
            } else if (!octal.matches("[0-7]+")) {
                System.out.println("Invalid octal number. Please enter digits from 0 to 7."); // Invalid octal
            } else {
                // Valid input, perform conversion and break the loop
                System.out.println("Decimal number is: " + octalToDecimal(octal));
                break;
            }
        }
    }

    /**
     * Handle conversion from hexadecimal to decimal. Repeats until valid input
     * is entered.
     */
    public static void handleHex(Scanner scanner) {
        while (true) {
            System.out.print("Enter hexadecimal number: ");
            String hex = scanner.nextLine().trim(); // Read and trim input

            if (hex.isEmpty()) {
                System.out.println("Error: No input provided."); // Empty input
            } else if (!hex.matches("[0-9a-fA-F]+")) {
                System.out.println("Invalid hexadecimal number. Please use 0-9, A-F."); // Invalid hex
            } else {
                // Valid input, perform conversion and break the loop
                System.out.println("Decimal number is: " + hexToDecimal(hex));
                break;
            }
        }
    }

    /**
     * Convert binary string to decimal integer manually.
     *
     * @param binary binary string
     * @return decimal equivalent
     */
    public static int binaryToDecimal(String binary) {
        int decimal = 0; // Resulting decimal value
        int power = 1;   // Current power of 2 (2^0)

        // Process digits from right to left
        for (int i = binary.length() - 1; i >= 0; i--) {
            int bit = binary.charAt(i) - '0'; // Convert char to int (0 or 1)
            decimal += bit * power;           // Add to result
            power *= 2;                       // Move to next power of 2
        }

        return decimal;
    }

    /**
     * Convert octal string to decimal integer manually.
     *
     * @param octal octal string
     * @return decimal equivalent
     */
    public static int octalToDecimal(String octal) {
        int decimal = 0; // Resulting decimal value
        int power = 1;   // Current power of 8 (8^0)

        // Process digits from right to left
        for (int i = octal.length() - 1; i >= 0; i--) {
            int digit = octal.charAt(i) - '0'; // Convert char to int (0–7)
            decimal += digit * power;          // Add to result
            power *= 8;                        // Move to next power of 8
        }

        return decimal;
    }

    /**
     * Convert hexadecimal string to decimal integer manually.
     *
     * @param hex hexadecimal string
     * @return decimal equivalent
     */
    public static int hexToDecimal(String hex) {
        int decimal = 0; // Resulting decimal value
        int power = 1;   // Current power of 16 (16^0)

        // Process characters from right to left
        for (int i = hex.length() - 1; i >= 0; i--) {
            char ch = hex.charAt(i);
            int value;

            // Convert hex character to numeric value
            if (ch >= '0' && ch <= '9') {
                value = ch - '0'; // '0' to '9'
            } else if (ch >= 'A' && ch <= 'F') {
                value = ch - 'A' + 10; // 'A' to 'F' -> 10 to 15
            } else {
                value = ch - 'a' + 10; // 'a' to 'f' -> 10 to 15
            }

            decimal += value * power; // Add to result
            power *= 16;              // Move to next power of 16
        }

        return decimal;
    }
}
