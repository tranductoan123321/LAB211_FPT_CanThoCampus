/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_s01;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * S01 - Manage student
 *
 * @author Tran Duc Toan - CE191605 25/5/2025
 */
public class Validator {

    // Set of valid month abbreviations (3 uppercase letters)
    private static final Set<String> VALID_MONTHS = new HashSet<String>() {
        {
            add("JAN");
            add("FEB");
            add("MAR");
            add("APR");
            add("MAY");
            add("JUN");
            add("JUL");
            add("AUG");
            add("SEP");
            add("OCT");
            add("NOV");
            add("DEC");
        }
    };

    /**
     * Checks if the given date string is valid and matches the format
     * "dd-MMM-yyyy". Example: "21-Jan-2002" is valid.
     *
     * @param dateStr the date string to validate
     * @return true if the date string is valid, false otherwise
     */
    public static boolean isValidDate(String dob) {
        // Check if the string is not empty or null
        if (!isNotEmpty(dob)) {
            return false;
        }

        // Validate overall format with regex: two digits, dash, three letters, dash, four digits
        if (!dob.matches("^\\d{2}-[A-Za-z]{3}-\\d{4}$")) {
            return false;
        }

        // Split the date string to check the month part
        String[] parts = dob.split("-");
        String month = parts[1].toUpperCase();

        // Check if the month is one of the valid abbreviations
        if (!VALID_MONTHS.contains(month)) {
            return false;
        }

        // Use SimpleDateFormat to check if the date itself is valid (e.g., no 30-Feb)
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
        sdf.setLenient(false); // Disable lenient parsing to strictly validate date

        try {
            sdf.parse(dob);  // Try parsing the date string
            return true;        // Parsing successful, date is valid
        } catch (ParseException e) {
            return false;       // Parsing failed, date is invalid
        }
    }

    /**
     * Formats a 3-character month string to proper case, with the first letter
     * uppercase and the remaining letters lowercase. Example: "jan" becomes
     * "Jan"
     *
     * @param month the month string to format
     * @return the formatted month string
     */
    public static String formatMonth(String month) {
        // Return original if null or not length 3
        if (month == null || month.length() != 3) {
            return month;
        }
        // Uppercase first character + lowercase the next two characters
        return month.substring(0, 1).toUpperCase() + month.substring(1).toLowerCase();
    }

    /**
     * Checks if a given string is not null and not empty after trimming
     * whitespace.
     *
     * @param str the string to check
     * @return true if the string contains non-whitespace characters, false
     * otherwise
     */
    public static boolean isNotEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }

    /**
     * Validates if the learning point (score) is within the valid range [0.0,
     * 10.0].
     *
     * @param point the score to validate
     * @return true if the score is between 0.0 and 10.0 inclusive, false
     * otherwise
     */
    public static boolean isValidPoint(double point) {
        return point >= 0.0 && point <= 10.0;
    }

    /**
     * Validates the student code format. The code must be non-empty and match
     * the pattern "SV" followed by exactly three digits. Example: "SV001" is
     * valid, "sv001" (case insensitive) is also valid.
     *
     * @param code the student code to validate
     * @return true if the code is valid, false otherwise
     */
    public static boolean isValidStudentCode(String code) {
        if (!isNotEmpty(code)) {
            return false;
        }
        // Match the pattern case-insensitively by converting code to uppercase first
        return code.toUpperCase().matches("^SV\\d{3}$");
    }

}
