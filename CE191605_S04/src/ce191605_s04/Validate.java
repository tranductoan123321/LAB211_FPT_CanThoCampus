/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_s04;

import java.security.MessageDigest;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/**
 * S04 Write a login function uses MD5 encryption for passwords (separate from
 * FPT Webmail software Project)
 *
 * @author Tran Duc Toan - CE191605 14/05/2025
 */
public class Validate {

    // Scanner object to read input from the keyboard
    private Scanner sc = new Scanner(System.in);

    /**
     * Method to input an integer within a specific range.
     *
     * @param mess message to prompt the user
     * @param min minimum allowed value
     * @param max maximum allowed value
     * @return a valid integer between min and max
     */
    public int inputInt(String mess, int min, int max) {
        // Display the prompt
        while (true) {
            try {
                System.out.print(mess);
                int number = Integer.parseInt(sc.nextLine().trim());
                if (number < min || number > max) {
                    System.out.println("Number must be in range [" + min + ", " + max + "]");
                } else {
                    return number;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    /**
     * General input method using regex for validation.
     *
     * @param message   the prompt message
     * @param regex     the regular expression to validate input
     * @param errorMsg  the error message when input does not match regex
     * @return          the valid input string
     */
    public String inputByRegex(String message, String regex, String errorMsg) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
                continue;
            }
            if (input.matches(regex)) {
                return input;
            } else {
                System.out.println(errorMsg);
            }
        }
    }

    /**
     * Input date with format dd/MM/yyyy and must not be in the future
     */
    public Date inputDate(String message) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        while (true) {
            System.out.print(message);
            String dateStr = sc.nextLine().trim();
            try {
                Date date = sdf.parse(dateStr);
                Date now = new Date();
                if (date.after(now)) {
                    System.out.println("Date cannot be in the future.");
                } else {
                    return date;
                }
            } catch (ParseException e) {
                System.out.println("Invalid date format. Please use dd/MM/yyyy.");
            }
        }
    }

    /**
     * Encrypts a string using MD5 hash
     */
    public static String toMD5(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] messageDigest = md.digest(input.getBytes());

        StringBuilder sb = new StringBuilder();
        for (byte b : messageDigest) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    // Predefined regex-based input helpers

    public String inputUsername() {
        return inputByRegex("Username: ", "^[a-zA-Z]{4,20}$", "Invalid username. Only letters allowed, 4-20 characters.");
    }

    public String inputPassword() {
        return inputByRegex("Password: ", "^[a-zA-Z0-9]{3,}$", "Invalid password. Only letters and digits allowed, min 3 characters.");
    }

    public String inputPhoneNumber() {
        return inputByRegex("Phone: ", "^0\\d{9,10}$", "Invalid phone number. Must start with 0 and be 10-11 digits.");
    }

    public String inputEmail() {
        return inputByRegex("Email: ", "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$", "Invalid email format.");
    }

    public String inputName() {
        return inputByRegex("Name: ", "^[a-zA-Z\\s]+$", "Invalid name. Only letters and spaces allowed.");
    }

    public String inputAddress() {
        return inputByRegex("Address: ", "^(?=.*[a-zA-Z0-9])[\\w\\s,./-]+$", "Invalid address. Must contain letters or digits, and allowed punctuation.");
    }
}
