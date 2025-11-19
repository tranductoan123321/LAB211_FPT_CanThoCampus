/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_l01;

import java.time.LocalDate;
import java.util.Scanner;

/**
 * L01 - Create a Java console program to manage students.
 * 
 * @author: Tran Duc Toan - CE191605 18/05/2025 
 */
public class MyLib {
    private static Scanner sc = new Scanner(System.in); // Scanner object to read console input

    /**
     * Reads an integer from user input within a specified range.
     * @param prompt The message to display when asking input.
     * @param errorMsg The message to show on invalid input.
     * @param min Minimum valid value.
     * @param max Maximum valid value.
     * @return A valid integer within [min, max].
     */
    public static int getInt(String prompt, String errorMsg, int min, int max) {
        int number = 0; // Holds parsed integer
        boolean isValid = false; // Flag to control input loop
        do {
            try {
                System.out.print(prompt); // Show input prompt
                number = Integer.parseInt(sc.nextLine().trim()); // Parse input string to int
                if (number < min || number > max) { // Check if number is out of range
                    throw new IllegalArgumentException();
                }
                isValid = true; // Input valid, exit loop
            } catch (IllegalArgumentException e) {
                System.out.println(errorMsg); // Show range error message
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid number."); // Non-integer input
            }
        } while (!isValid); // Loop until valid input
        return number; // Return valid integer
    }

    /**
     * Reads a valid student ID from user input.
     * The ID must start with "CE" followed by exactly 6 digits.
     * @param inputMessage Prompt message for input.
     * @param lengthLimit Expected total length of the ID.
     * @return A valid student ID string.
     */
    public static String getValidID(String inputMessage, int lengthLimit) {
        String str = ""; // Store user input
        boolean isValid = false; // Control loop
        do {
            try {
                System.out.print(inputMessage); // Prompt user to enter ID
                str = sc.nextLine().trim(); // Read and trim whitespace
                if (str.isEmpty()) {
                    throw new IllegalArgumentException("Input cannot be empty."); // Empty input error
                }
                if (!str.toUpperCase().startsWith("CE")) { // Must start with "CE"
                    throw new IllegalArgumentException("ID must start with 'CE'.");
                }
                String numericPart = str.substring(2); // Extract digits part after "CE"
                if (numericPart.length() != 6) { // Check length of digits
                    throw new IllegalArgumentException("ID must have exactly 6 digits after 'CE'.");
                }
                for (int i = 0; i < numericPart.length(); i++) {
                    char currentChar = numericPart.charAt(i);
                    if (!Character.isDigit(currentChar)) { // Each char must be digit
                        throw new IllegalArgumentException("Invalid character '" + currentChar + "' at position " + (i + 3) + ". Only digits allowed after 'CE'.");
                    }
                }
                str = "CE" + numericPart; // Normalize ID to uppercase prefix "CE"
                if (str.length() != lengthLimit) { // Check total length
                    throw new IllegalArgumentException("ID must be exactly " + lengthLimit + " characters long.");
                }
                isValid = true; // Input valid
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage()); // Show detailed error message
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid ID (e.g., CE123456).");
            }
        } while (!isValid); // Repeat until valid input
        return str; // Return valid ID
    }

    /**
     * Reads a valid semester string from user input.
     * The semester format is two letters (SP, SU, FA) followed by a two-digit year.
     * The year must be between 17 (2017) and the current year.
     * @param inputMessage Prompt message.
     * @param length Expected length of semester string.
     * @return Valid semester string.
     */
    public static String getValidSemester(String inputMessage, int length) {
        String str = ""; // Store user input
        boolean isValid = false; // Loop control
        LocalDate currentDate = LocalDate.now(); // Get current date
        int currentYear = currentDate.getYear() % 100; // Get last two digits of year
        int currentMonth = currentDate.getMonthValue(); // Get current month

        do {
            try {
                System.out.print(inputMessage); // Prompt user
                str = sc.nextLine().trim().toUpperCase(); // Read and uppercase input
                if (str.length() != length) { // Validate length
                    throw new IllegalArgumentException();
                }
                for (int i = 0; i < str.length(); i++) {
                    if (i < 2 && !Character.isLetter(str.charAt(i))) { // First two chars must be letters
                        throw new IllegalArgumentException();
                    } else if (i >= 2 && !Character.isDigit(str.charAt(i))) { // Remaining must be digits
                        throw new IllegalArgumentException();
                    }
                }
                String prefix = str.substring(0, 2); // Extract semester prefix
                if (!prefix.equals("SU") && !prefix.equals("SP") && !prefix.equals("FA")) { // Valid prefixes only
                    throw new IllegalArgumentException();
                }
                int year = Integer.parseInt(str.substring(2)); // Extract year number
                if (year < 17 || year > currentYear) { // Year in range
                    throw new IllegalArgumentException();
                }
                if (year == currentYear) { // If current year, check semester vs current month
                    if (currentMonth <= 4 && !prefix.equals("SP")) {
                        throw new IllegalArgumentException();
                    } else if (currentMonth <= 8 && !(prefix.equals("SU") || prefix.equals("SP"))) {
                        throw new IllegalArgumentException();
                    } else if (!(prefix.equals("FA") || prefix.equals("SU") || prefix.equals("SP"))) {
                        throw new IllegalArgumentException();
                    }
                }
                isValid = true; // Input valid
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid semester! Must be " + length + " characters, from SP17 to current semester (e.g., SP" + currentYear + ").");// if the time from the input is longer than now
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid semester (e.g., SP25).");//if the inout is empty
            }
        } while (!isValid); // Repeat until valid semester
        return str; // Return valid semester
    }

    /**
     * Reads and validates a full name input.
     * The name must contain at least 2 words, only letters and spaces allowed,
     * and length must be between from and to.
     * @param inputMessage Prompt to display.
     * @param errorMessage Message to show on invalid input.
     * @param from Minimum length.
     * @param to Maximum length.
     * @return Normalized valid name string.
     */
    public static String getValidName(String inputMessage, String errorMessage, int from, int to) {
        String str = ""; // Input string
        boolean isValid = false; // Loop control
        do {
            try {
                System.out.print(inputMessage); // Prompt user
                str = sc.nextLine().trim(); // Read and trim
                String[] words = str.split("\\s+"); // Split by spaces
                if (words.length < 2) { // Must be at least two words
                    throw new IllegalArgumentException();
                }
                str = getNormalizedString(str); // Normalize case
                if (str.isEmpty()) { // Empty check
                    throw new IllegalArgumentException();
                }
                for (int i = 0; i < str.length(); i++) {
                    if (!(Character.isAlphabetic(str.charAt(i)) || Character.isSpaceChar(str.charAt(i)))) { // Only letters and spaces
                        throw new IllegalArgumentException();
                    }
                }
                if (str.length() < from || str.length() > to) { // Length range check
                    throw new IllegalArgumentException();
                }
                isValid = true; // Valid name
            } catch (IllegalArgumentException e) {
                System.out.println(errorMessage); // Show error
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a name with at least 2 words (e.g., Tran Toan).");// if the number of string is min than 2, show the error
            }
        } while (!isValid); // Repeat until valid input
        return str; // Return normalized name
    }

    /**
     * Reads a valid course name input.
     * Only accepts "Java", ".Net", or "C/C++" (case-insensitive).
     * @param inputMessage Prompt message.
     * @return Valid course name with normalized capitalization.
     */
    public static String getValidCourse(String inputMessage) {
        String str = ""; // Input string
        boolean isValid = false; // Loop control
        String[] validCourses = {"Java", ".Net", "C/C++"}; // Allowed courses

        do {
            try {
                System.out.print(inputMessage); // Prompt user
                str = sc.nextLine().trim(); // Read input

                if (str.isEmpty()) throw new IllegalArgumentException("Input cannot be empty."); // Empty input check

                for (String valiCourse : validCourses) {
                    if (str.equalsIgnoreCase(valiCourse)) { // Check case-insensitive match
                        isValid = true;
                        str = valiCourse; // Normalize capitalization
                        break;
                    }
                }
                if (!isValid) {
                    throw new IllegalArgumentException("Invalid course. Please enter Java, .Net, or C/C++.");//show error if invalid input or not the same with 3 courses
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage()); // Show error message
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid course (e.g., Java, .Net, C/C++).");//if not these 3 subject, show error
            }
        } while (!isValid); // Loop until valid input
        return str; // Return valid course
    }

    /**
     * Normalize a string: trim, capitalize first letter of each word, lowercase others.
     * @param str Input string.
     * @return Normalized string.
     */
    public static String getNormalizedString(String str) {
        if (str == null || str.trim().isEmpty()) {
            return ""; // Return empty string if null or blank
        }
        StringBuilder sb = new StringBuilder(); // StringBuilder for result
        String[] parts = str.trim().split("\\s+"); // Split by spaces
        for (String string : parts) {
            if (!string.isEmpty()) {
                sb.append(Character.toUpperCase(string.charAt(0))); // Capitalize first char
                for (int i = 1; i < string.length(); i++) {
                    sb.append(Character.toLowerCase(string.charAt(i))); // Lowercase rest
                }
                sb.append(" "); // Append space between words
            }
        }
        return sb.toString().trim(); // Return trimmed normalized string
    }

    /**
     * Reads a "Y" or "N" input from the user.
     * @param inputMessage Prompt message.
     * @param errorMessage Error message on invalid input.
     * @return Uppercase "Y" or "N".
     */
    public static String getValidYesNo(String inputMessage, String errorMessage) {
        String str = ""; // Input string
        boolean isValid = false; // Loop control
        do {
            try {
                System.out.print(inputMessage); // Prompt user
                str = sc.nextLine().trim().toUpperCase(); // Read input uppercase
                if (!str.equals("Y") && !str.equals("N")) { // Only "Y" or "N"
                    throw new IllegalArgumentException(errorMessage);
                }
                isValid = true; // Valid input
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage()); // Show error message
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter 'Y' or 'N'.");//show error if the input !y or !n
            }
        } while (!isValid); // Loop until valid
        return str; // Return "Y" or "N"
    }

    /**
     * Reads "U" or "D" input for update/delete choice.
     * @param inputMessage Prompt message.
     * @param errorMessage Error message for invalid input.
     * @return Uppercase "U" or "D".
     */
    public static String getValidUpdateOrDelete(String inputMessage, String errorMessage) {
        String str = ""; // Input string
        boolean isValid = false; // Loop control
        do {
            try {
                System.out.print(inputMessage); // Prompt user
                str = sc.nextLine().trim().toUpperCase(); // Read input uppercase
                if (!str.equals("U") && !str.equals("D")) { // Only "U" or "D"
                    throw new IllegalArgumentException(errorMessage);
                }
                isValid = true; // Valid input
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage()); // Show error message
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter 'U' or 'D'.");//must be U(UPDATE) or D(DELETE), reject other characters
            }
        } while (!isValid); // Loop until valid input
        return str; // Return "U" or "D"
    }

    /**
     * Reads a search term string input.
     * The search term cannot be empty and length must be less or equal to 25.
     * @param inputMessage Prompt message.
     * @param errorMessage Error message on invalid input.
     * @return Valid search term string.
     */
    public static String getValidSearchTerm(String inputMessage, String errorMessage) {
        String str = ""; // Input string
        boolean isValid = false; // Loop control
        do {
            try {
                System.out.print(inputMessage); // Prompt user
                str = sc.nextLine().trim(); // Read input and trim
                if (str.isEmpty() || str.length() > 25) { // Check empty or too long
                    throw new IllegalArgumentException(errorMessage);
                }
                isValid = true; // Valid input
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage()); // Show error message
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid search term.");// show error if empty
            }
        } while (!isValid); // Loop until valid input
        return str; // Return search term
    }

    /**
     * Close the scanner resource.
     */
    public static void closeScanner() {
        sc.close(); // Close Scanner to free resource
    }
}
