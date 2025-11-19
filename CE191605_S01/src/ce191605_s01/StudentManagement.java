/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_s01;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * S01 - Manage student
 *
 * @author Tran Duc Toan - CE191605 25/5/2025
 */
public class StudentManagement {

    private ArrayList<Student> students = new ArrayList<>();  // List to store students
    private Scanner sc = new Scanner(System.in);  // Scanner object to read user input

    /**
     * Add a new student to the student list. This method collects all student
     * info with validation: - Student code must follow the format "SVxxx" (case
     * insensitive), unique. - Student name must not be empty and will be
     * formatted with capitalized words. - Date of birth must be in format
     * "dd-MMM-yyyy" (e.g. 21-Jan-2002). - Learning point must be a number
     * between 0.0 and 10.0. After successful input, the new student is added to
     * the list.
     */
    public void addStudent() {
        String code;

        // Loop input and validate student code
        do {
            System.out.print("Student code (format SV001): ");
            code = sc.nextLine().trim();

            if (!Validator.isNotEmpty(code)) {  // Check if empty
                System.out.println("Student code cannot be empty.");
                continue;
            }

            if (!code.matches("^sv\\d{3}$") && !code.matches("^SV\\d{3}$") && !code.matches("^Sv\\d{3}$") && !code.matches("^sV\\d{3}$")) {  // Validate format sv + 3 digits
                System.out.println("Student code must start with 'sv' followed by exactly 3 digits.");
                continue;
            }

            if (isCodeExist(code)) {  // Check for duplicate code
                System.out.println("Student code already exists. Please enter another one.");
                continue;
            }
            break;  // Exit loop if valid
        } while (true);

        code = code.toUpperCase();  // Convert to uppercase for consistency

        String name;
        // Loop input and validate student name
        do {
            
            System.out.print("Student name: ");
            name = sc.nextLine().trim();

            if (!Validator.isNotEmpty(name)) {  // Name cannot be empty
                System.out.println("Student name cannot be empty.");
                continue;
            }
            if (!name.matches("[a-zA-Z ]+")) { // Name cannot contain with number
                System.out.println("Student name must only contain letters and spaces.");
                continue;
            }

            name = formatName(name);  // Format name (capitalize words)
            break;
        } while (true);

        String dob;
        // Loop input and validate date of birth
        do {
            
            System.out.print("Date of birth (dd-MMM-yyyy, e.g. 21-Jan-2002): ");
            dob = sc.nextLine().trim();
            if (!Validator.isNotEmpty(dob)) {  // DOB cannot be empty
                System.out.println("Date of birth cannot be empty.");
                continue;
            }

            if (!Validator.isValidDate(dob)) {  // Validate date format
                System.out.println("Invalid date format. Must be dd-MMM-yyyy (e.g. 21-Jan-2002).");
                continue;
            }
            break; // Exit loop if everything is valid
        } while (true);

        double point;
        // Loop input and validate learning point
        do {
            System.out.print("Learning point (0.0 - 10.0): ");
            String input = sc.nextLine().trim();

            if (!Validator.isNotEmpty(input)) {  // Point cannot be empty
                System.out.println("Learning point cannot be empty.");
                continue;
            }

            try {
                point = Double.parseDouble(input);  // Convert to double
                if (point < 0.0 || point > 10.0) {  // Validate range
                    System.out.println("Point must be between 0.0 and 10.0.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {  // Handle invalid number
                System.out.println("Invalid number format. Please enter a valid number.");
            }
        } while (true);

        // Add new student with collected data to the list
        students.add(new Student(code, name, dob, point));
    }

    /**
     * Check if a student code already exists in the student list.
     *
     * @param code The student code to check (case insensitive).
     * @return true if code exists, false otherwise.
     */
    private boolean isCodeExist(String code) {
        for (Student s : students) {
            if (s.getCode().equalsIgnoreCase(code)) {
                return true;  // Found duplicate
            }
        }
        return false;  // No duplicate found
    }

    /**
     * Format a student's name to capitalize the first letter of each word, and
     * make all other letters lowercase. Example: "ngUYEn van biNH" -> "Nguyen
     * Van Binh"
     *
     * @param name The raw input name string.
     * @return The formatted name string.
     */
    private String formatName(String name) {
        if (name == null || name.isEmpty()) {
            return name;  // Return as-is if empty or null
        }

        String[] words = name.split("\\s+");  // Split by whitespace
        StringBuilder formattedName = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                // Capitalize first character + lowercase the rest
                formattedName.append(word.substring(0, 1).toUpperCase())
                        .append(word.substring(1).toLowerCase())
                        .append(" ");
            }
        }

        return formattedName.toString().trim();  // Remove trailing space
    }

    /**
     * Find students whose name contains the search term (case insensitive),
     * then display their details. If none found, print "Student not found."
     */
    public void findStudentByName() {
        System.out.print("Please enter student name: ");
        String searchName = sc.nextLine().trim();
        if (searchName.isEmpty()) {
            System.out.println("Search name cannot be empty.");
            return;  // Exit if input is empty
        }

        boolean found = false;
        System.out.println("Student list:");
        System.out.println("---------------------------");
        for (Student s : students) {
            // Check if student's name contains search term (ignore case)
            if (s.getName().toLowerCase().equalsIgnoreCase(searchName.toLowerCase())) {
                s.display();  // Display matching student info
                found = true;
                System.out.println("---------------------------");
            }
        }
        

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    /**
     * Display all students currently stored in the student list. If no
     * students, prints a notification message.
     */
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student in the list.");  // Inform if empty
            return;
        }

        System.out.println("Student list:");
        System.out.println("---------------------------");

        // Loop to display each student's information
        for (Student s : students) {
            s.display();
            System.out.println("---------------------------");
        }
    }

    /**
     * Get the user's menu choice from the console input. Only accept integers
     * from 1 to 4. Keep prompting the user until valid input is entered.
     *
     * @return The chosen menu option (1 to 4).
     */
    public int getMenuChoice() {
        while (true) {
            try {
                String input = sc.nextLine().trim();

                if (!Validator.isNotEmpty(input)) {  // Input must not be empty
                    System.out.print("Input cannot be empty. Enter a number (1-4): ");
                    continue;
                }

                int choice = Integer.parseInt(input);  // Parse input to integer

                if (choice >= 1 && choice <= 4) {  // Validate range
                    return choice;
                }

                System.out.print("Choice must be from 1-4. Try again: ");
            } catch (NumberFormatException e) {//throw an exeption if input is empty
                System.out.print("Invalid input. Enter a number (1-4): ");
            }
        }
    }

    /**
     * Saves the list of students to a text file named "students.txt".
     *
     * Each student's information is written line by line, with a "#" symbol
     * used as a separator between different student entries. The file will
     * contain: - Student code - Student name - Date of birth - Learning point
     * (grade/score)
     *
     * If the file already exists, it will be overwritten. If an error occurs
     * during file writing, an error message will be printed.
     */
    public void saveToFile() {
        // Name of the file to write the student data to
        String filename = "students.txt";

        // Try-with-resources to ensure the writer is closed properly after use
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {

            // Loop through the list of students
            for (Student student : students) {
                // Write the student's code to the file
                writer.println("Student code: " + student.getCode());

                // Write the student's name to the file
                writer.println("Student name: " + student.getName());

                // Write the student's date of birth to the file
                writer.println("Date of birth: " + student.getDob());

                // Write the student's learning point (e.g., GPA or score)
                writer.println("Learning point: " + student.getPoint());

                // Write a separator line to distinguish between students
                writer.println("#"); // <-- Separator between student entries
            }

            // Print a message indicating successful saving
            System.out.println("Student data saved to " + filename);

        } catch (IOException e) {
            // Handle any IO exceptions (e.g., file write errors)
            System.out.println("An error occurred while saving student data.");
        }
    }

    /**
     * Loads student data from the "students.txt" file into the students list.
     *
     * The method reads the file line by line, expecting the following format
     * for each student: Student code: <code>
     * Student name: <name>
     * Date of birth: <dob>
     * Learning point: <point>
     * #
     *
     * Each "#" line acts as a separator between student entries. Before
     * loading, the current students list is cleared. If the file is missing or
     * an error occurs, an error message is printed.
     */
    public void loadFromFile() {
        String filename = "students.txt";

        // Clear the current student list before loading from file
        students.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) { //read file
            String line;
            String code = null, name = null, dob = null;
            double point = 0.0;

            // Read the file line by line
            while ((line = reader.readLine()) != null) {
                // Extract student code
                if (line.startsWith("Student code: ")) {
                    code = line.substring("Student code: ".length());
                } // Extract student name
                else if (line.startsWith("Student name: ")) {
                    name = line.substring("Student name: ".length());
                } // Extract date of birth
                else if (line.startsWith("Date of birth: ")) {
                    dob = line.substring("Date of birth: ".length());
                } // Extract learning point (e.g., GPA or score)
                else if (line.startsWith("Learning point: ")) {
                    point = Double.parseDouble(line.substring("Learning point: ".length()));
                } // When a separator "#" is found, create a new Student object and add it to the list
                else if (line.equals("#")) {
                    if (code != null && name != null && dob != null) {
                        Student student = new Student(code, name, dob, point);
                        students.add(student);
                    }
                    // Reset temporary variables for the next student
                    code = null;
                    name = null;
                    dob = null;
                    point = 0.0;
                }
            }
            System.out.println("Student data loaded from " + filename); //print file name that student date loaded from
        } catch (IOException e) {
            System.out.println("An error occurred while loading student data."); //not have file
        }
    }

}
