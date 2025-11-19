/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_l01;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/**
 * L01 - Create a Java console program to manage students.
 *
 * @author Tran Duc Toan - CE191605 18/05/2025
 */
public class StudentManagement {

    private ArrayList<Student> students;  // List of all students
    private ArrayList<Student> tmpStudents;  // Temporary list used for search/filter results
    private String info;  // Stores info text for display

    /**
     * Constructs a new StudentManagement instance.
     */
    public StudentManagement() {
        this.students = new ArrayList<>();   // Initialize the main student list
        this.tmpStudents = new ArrayList<>(); // Initialize the temporary list
    }

    /**
     * Gets the list of all students.
     *
     * @return an ArrayList of students
     */
    public ArrayList<Student> getStudents() {
        return students;  // Return the full student list
    }

    /**
     * Gets the temporary list of students.
     *
     * @return an ArrayList of temporary students
     */
    public ArrayList<Student> getTmpStudents() {
        return tmpStudents;  // Return the temp student list
    }

    /**
     * Gets additional information about the current operation.
     *
     * @return a string containing operation information
     */
    public String getInfo() {
        return info;  // Return current info string
    }

    /**
     * Checks if a student code exists in the student list.
     *
     * @param code the student code to check
     * @return true if the code exists, false otherwise
     */
    public boolean isCodeExist(String code) {
        for (Student student : students) {
            if (student.getCode().equals(code)) {  // Compare codes for equality
                return true;  // Found existing code
            }
        }
        return false;  // Code not found
    }

    /**
     * Checks if a student is enrolled in a specific course for a given
     * semester.
     *
     * @param code the student code
     * @param semester the semester
     * @param course the course name
     * @return true if the student is enrolled, false otherwise
     */
    public boolean isCourseExist(String code, String semester, String course) {
        for (Student student : students) {
            // Check if code, semester, and course match
            if (student.getCode().equals(code) && student.getSemester().equals(semester)
                    && student.getCourseName().equals(course)) {
                return true;  // Course already registered for student this semester
            }
        }
        return false;  // Not found
    }

    /**
     * Retrieves the student name based on the student code.
     *
     * @param code the student code
     * @return the student's name, or null if not found
     */
    public String getStudentNameByCode(String code) {
        for (Student student : students) {
            if (student.getCode().equals(code)) {  // Match code
                return student.getStudentName();  // Return name
            }
        }
        return null;  // Not found
    }

    /**
     * Counts the number of unique courses ("Java", ".Net", "C/C++") in a given
     * semester.
     *
     * @param semester The semester to check (e.g., "SP25", "SU23").
     * @return The number of unique courses (0 to 3).
     */
    public int countUniqueCoursesInSemester(String semester) {
        HashSet<String> uniqueCourses = new HashSet<>();  // Use set to avoid duplicates
        for (Student student : students) {
            if (student.getSemester().equals(semester)) {  // Match semester
                String course = student.getCourseName();
                if (course.equals("Java") || course.equals(".Net") || course.equals("C/C++")) {
                    uniqueCourses.add(course);  // Add course to set if valid
                }
            }
        }
        return uniqueCourses.size();  // Return count of unique courses
    }

    /**
     * Finds and stores students by their code.
     *
     * @param code the student code to search for
     */
    public void findStudentsByCode(String code) {
        tmpStudents.clear();  // Clear previous search results
        for (Student student : students) {
            if (student.getCode().equals(code)) {  // Match code
                tmpStudents.add(student);  // Add to temp list
            }
        }
    }

    /**
     * Finds students whose ID or name contains the given search term and adds
     * them to tmpStudents.
     *
     * @param searchTerm the term to search for in ID or name
     */
    public void findStudentsByTerm(String searchTerm) {
        tmpStudents.clear();  // Clear temp list before new search
        for (Student student : students) {
            // Case-insensitive match of code or name containing searchTerm
            if (student.getCode().toUpperCase().equalsIgnoreCase(searchTerm.toUpperCase())
                    || student.getStudentName().toUpperCase().equalsIgnoreCase(searchTerm.toUpperCase())) {
                tmpStudents.add(student);  // Add matching student
            }
        }
    }

    /**
     * Sorts the temporary student list by student name in a case-insensitive
     * manner.
     */
    public void sortByName() {
        // Sort the list of students (tmpStudents) using a custom comparator
        Collections.sort(tmpStudents, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                // Compare student names in a case-insensitive manner
                // Returns a error if can't found the student name of id
                // Returns a list with first name or last name or both of student that we just give to the system
                return o1.getStudentName().compareToIgnoreCase(o2.getStudentName());
                // return Integer.compare(o1.getStudentName().length(), o2.getStudentName().length());
            }
        });
    }

    /**
     * Updates the student name for all records with the given code.
     *
     * @param code the student code to update
     * @param newName the new student name
     */
    public void updateStudentNameByCode(String code, String newName) {
        for (Student student : students) {
            if (student.getCode().equalsIgnoreCase(code)) {  // Match ignoring case
                student.setStudentName(newName);  // Update name
            }
        }
        findStudentsByCode(code);  // Refresh tmpStudents with updated records
        displaySearchResult();  // Update info for display
    }

    /**
     * Displays the results of a search operation on the console.
     */
    public void displaySearchResult() {
        String result = "";
        // Add table header
        result += "+-----+--------------+---------------------------+----------+--------+\n";
        result += "| No. | Student ID   | Student name              | Semester | Course |\n";
        result += "+-----+--------------+---------------------------+----------+--------+\n";
        int no = 1;
        // Iterate through the list of searched students (temporary list)
        for (Student student : tmpStudents) {
            // Append student details with row number using formatted string
            result += String.format("| %3d " + student.toString(), no++);
        }
        // Add table footer
        result += "+-----+--------------+---------------------------+----------+--------+\n";
        this.info = result; // Save the result string to the info field
    }

    /**
     * Displays all students in the list.
     */
    public void displayAllStudents() {
        // Check if the list of students is empty
        if (students.isEmpty()) {
            System.out.println("No students available to display.");
            this.info = "No students available to display.";
            return;
        }
        String result = "";
        // Add table header
        result += "+-----+--------------+---------------------------+----------+--------+\n";
        result += "| No. | Student ID   | Student name              | Semester | Course |\n";
        result += "+-----+--------------+---------------------------+----------+--------+\n";
        int no = 1;
        // Loop through all students
        for (Student student : students) {
            // Append student details with row number using formatted string
            result += String.format("| %-3d " + student.toString(), no++);
        }
        // Add table footer
        result += "+-----+--------------+---------------------------+----------+--------+\n";
        this.info = result; // Save the result string to the info field
    }

    /**
     * Generates and prints a report showing each student's course and the total
     * number of times they are enrolled in that course. The result is sorted in
     * ascending order by the total number of enrollments.
     */
    public void report() {
        // Initialize result string to build the report output
        String result = "";

        // Add the top border and header row of the report table
        result += "+-----+--------------+---------------------------+--------+-----------------+\n";
        result += "| No. | Student ID   | Student name              | Course | Total of course |\n";
        result += "+-----+--------------+---------------------------+--------+-----------------+\n";

        // Create a map to count how many times each student takes each course
        HashMap<String, Integer> totalCourse = new HashMap<>();

        // Loop through all students to populate totalCourse map
        for (Student student : students) {
            // Generate a unique key based on student ID and course name
            String key = student.getCode() + "-" + student.getCourseName();

            // Increment the count of this student-course pair
            totalCourse.put(key, totalCourse.getOrDefault(key, 0) + 1);
        }

        // Create a set to keep track of already processed student-course pairs
        HashSet<String> processed = new HashSet<>();

        // Create a list to store rows that will be shown in the report
        List<String[]> reportRows = new ArrayList<>();

        // Loop through students again to build unique report rows
        for (Student student : students) {
            // Create the same unique key as before
            String key = student.getCode() + "-" + student.getCourseName();

            // Check if this student-course pair has already been processed
            if (!processed.contains(key)) {
                // Mark this key as processed
                processed.add(key);

                // Retrieve the total course count for this student-course pair
                int total = totalCourse.get(key);

                // Add an array representing one row of the report to the list
                reportRows.add(new String[]{
                    student.getCode(), // Student ID
                    student.getStudentName(), // Student Name
                    student.getCourseName(), // Course Name
                    String.valueOf(total) // Total course count
                });
            }
        }

        // Sort the report rows based on total course count in ascending order
        reportRows.sort(Comparator.comparingInt(row -> Integer.parseInt(row[3])));
        reportRows.sort(Comparator.comparing(row -> (row[1])));
        // Row number counter for report output
        int no = 1;

        // Loop through the sorted report rows to format the output string
        for (String[] row : reportRows) {
            // Append a formatted line for each row to the result string
            result += String.format("| %-3d | %-12s | %-25s | %-6s | %15s |\n",
                    no++, row[0], row[1], row[2], row[3]);
        }

        // Add the bottom border of the report table
        result += "+-----+--------------+---------------------------+--------+-----------------+\n";

        // Store the final report string to the 'info' field
        this.info = result;

        // Print the report to the console
        System.out.println(result);
    }

    /**
     * Creates a new student and adds to the list.
     */
    public void createStudent() {
        String continueChoice;
        do {
            // Prompt for student ID with validation (8 chars)
            String code = MyLib.getValidID("Enter student ID: ", 8);
            String name;
            if (!isCodeExist(code)) {
                // New code: prompt for student name with validation
                name = MyLib.getValidName("Enter student name: ",
                        "Invalid name! Please enter at least 2 words, letters only, length 3-25.", 3, 25);
            } else {
                // Existing code: retrieve name
                name = getStudentNameByCode(code);
                System.out.println("Student name: " + name);
            }
            String semester;
            int studentCourseCount;
            do {
                // Prompt for semester with validation (4 chars)
                semester = MyLib.getValidSemester("Enter semester: ", 4);
                studentCourseCount = 0;
                for (Student student : students) {
                    if (student.getCode().equals(code) && student.getSemester().equals(semester)) {
                        studentCourseCount++;  // Count courses for this student-semester
                    }
                }
                if (studentCourseCount >= 3) {
                    // Limit to 3 courses per semester for one student
                    System.out.println("Student " + code + " has already registered 3 courses in semester " + semester + ". Please enter a different semester.");
                }
            } while (studentCourseCount >= 3);

            String course;
            do {
                // Prompt for course with validation
                course = MyLib.getValidCourse("Enter course (Java, .Net, C/C++): ");
                if (isCourseExist(code, semester, course)) {
                    System.out.println("Students are not allowed to take 2 " + course + " courses in 1 semester.");
                }
            } while (isCourseExist(code, semester, course));

            if (students.size() >= 2) {
                // Limit total students to 10; confirm to continue
                if (!MyLib.getValidYesNo("Do you want to order now (Y/N)?",
                        "Invalid input. Please enter 'Y' or 'N'.").equalsIgnoreCase("Y")) {
                    break;  // Stop if user declines
                }
            }
            // Add new student record
            students.add(new Student(code, name, semester, course));
            System.out.println("--> Student created successfully.");
            displayAllStudents();  // Show updated list
            System.out.println(getInfo());

            // Ask user if continue adding students
            continueChoice = MyLib.getValidYesNo("Do you want to continue adding another student? (Y/N): ",
                    "Invalid input. Please enter 'Y' or 'N'.");
        } while (continueChoice.equalsIgnoreCase("Y"));
    }

    /**
     * Searches and sorts students by ID or name.
     */
    public void findAndSort() {
        while (true) {
            if (students.isEmpty()) {
                System.out.println("The student list is empty. Cannot perform search.");  // Cannot search empty list
                return;
            }
            tmpStudents.clear();  // Clear previous search results
            // Prompt for search term with validation
            String searchTerm = MyLib.getValidSearchTerm("Enter part of ID or Name to search: ",
                    "Invalid input! Search term must be non-empty, max 25 characters (e.g., CE191605 or Tran).");
            findStudentsByTerm(searchTerm);  // Search by term
            if (tmpStudents.isEmpty()) {
                System.out.println("No students found with the given criteria.");  // No results
                return;
            }
            sortByName();  // Sort search results by name
            displaySearchResult();  // Prepare info display
            System.out.println("Search Results: ");
            System.out.println(getInfo());  // Show search results info
            // Ask to continue searching
            String answer = MyLib.getValidYesNo("Do you want to continue searching? (Y/N): ",
                    "Invalid input. Please enter 'Y' or 'N'.");
            if (!answer.equalsIgnoreCase("Y")) {
                break;  // Exit loop if user says no
            }
        }
    }

    /**
     * Updates or deletes a student record based on user choice. It first checks
     * if the student list is empty, then prompts the user to select a student
     * by ID and choose whether to update or delete that student record. If
     * updating, it calls updateStudent(), if deleting, it calls
     * deleteStudentRecord().
     */
    public void updateOrDelete() {
        if (students.isEmpty()) { // Check if student list is empty
            System.out.println("The student list is empty. Cannot perform update or delete."); // Inform user
            return; // Exit the method early
        }
        System.out.println("List of all students available for update/delete:"); // Show header
        displayAllStudents(); // Display all students
        System.out.println(getInfo()); // Print some additional info or footer

        String code = MyLib.getValidID("Enter student ID to update/delete: ", 8); // Prompt and validate student ID input

        if (!isCodeExist(code)) { // Check if entered ID exists
            System.out.println("Student with ID " + code + " not found."); // Inform if ID not found
            return; // Exit if not found
        }
        findStudentsByCode(code); // Find and store students with given ID in tmpStudents

        System.out.println("Records for Student ID " + code + ":"); // Inform which records are shown
        displaySearchResult(); // Display records found for the ID
        System.out.println(getInfo()); // Additional info or footer

        String choice = MyLib.getValidUpdateOrDelete("Do you want to update (U) or delete (D) the student? ",
                "Invalid input. Please choose U or D."); // Ask user to choose update or delete

        if (choice.equalsIgnoreCase("U")) { // If update chosen
            updateStudent(code); // Call update method
        } else if (choice.equalsIgnoreCase("D")) { // If delete chosen
            deleteStudentRecord(code); // Call delete method
        }
    }

    /**
     * Updates a student's information including their name, semester, and
     * course. It asks whether to keep the old name or enter a new one. Then it
     * lists the semesters associated with the student and asks which one to
     * update. Next, it allows updating the semester and course with validation
     * to avoid duplicates.
     *
     * @param code the student code to update
     */
    private void updateStudent(String code) {
        String oldName = getStudentNameByCode(code); // Get current name of student
        String newName = oldName; // Initialize newName with oldName
        String keepName; // Variable to hold user's choice to keep or change name

        do { // Loop until valid input (Y/N) for keeping old name
            keepName = MyLib.getValidYesNo("Do you want to keep the old name '" + oldName + "'? (Y/N): ",
                    "Invalid input. Please enter 'Y' or 'N'."); // Prompt user
            if (!keepName.equalsIgnoreCase("Y") && !keepName.equalsIgnoreCase("N")) { // Validate input
                System.out.println("Invalid choice. Please try again."); // Warn if invalid
            }
        } while (!keepName.equalsIgnoreCase("Y") && !keepName.equalsIgnoreCase("N")); // Repeat until valid

        if (keepName.equalsIgnoreCase("N")) { // If user wants to change the name
            do { // Loop until valid new name entered
                newName = MyLib.getValidName("Enter student new name: ",
                        "Invalid name! Please enter at least 2 words, letters only, length 3-25", 3, 25); // Prompt for new name with validation
                if (newName == null || newName.isEmpty()) { // Check if input empty
                    System.out.println("Name cannot be empty. Please try again."); // Warn user
                }
            } while (newName == null || newName.isEmpty()); // Repeat until valid
        }

        updateStudentNameByCode(code, newName); // Update student name in records

        int semesterCount = 0; // Counter for unique semesters found
        String[] semesters = new String[tmpStudents.size()]; // Array to store unique semesters

        for (Student student : tmpStudents) { // Iterate through temporary list of students matching the code
            if (student.getCode().equalsIgnoreCase(code)) { // Check student code matches
                boolean isNew = true; // Flag for new semester

                for (int i = 0; i < semesterCount; i++) { // Check if semester already in list
                    if (semesters[i] != null && semesters[i].equals(student.getSemester())) {
                        isNew = false; // Found duplicate semester, set flag false
                        break; // Stop inner loop
                    }
                }

                if (isNew) { // If semester is new
                    semesters[semesterCount++] = student.getSemester(); // Add semester and increment count
                }
            }
        }

        if (semesterCount == 0) { // If no semesters found
            System.out.println("No semesters found for student ID " + code + ". Please add a semester first."); // Inform user
            return; // Stop update process
        }

        System.out.println("Available semesters for " + code + ":"); // Show available semesters
        for (int i = 0; i < semesterCount; i++) { // Iterate through semesters found
            System.out.println((i + 1) + ". " + semesters[i]); // Display each semester with numbering
        }

        int semesterIndex; // Variable to hold user choice of semester index

        do { // Loop until user inputs a valid semester selection
            semesterIndex = MyLib.getInt("Select semester to update (1 to " + semesterCount + "): ",
                    "Invalid input! Please enter a valid number.", 1, semesterCount) - 1; // Prompt user for selection
            if (semesterIndex < 0 || semesterIndex >= semesterCount) { // Validate range
                System.out.println("Invalid semester selection. Please try again."); // Warn invalid choice
            }
        } while (semesterIndex < 0 || semesterIndex >= semesterCount); // Repeat until valid

        String oldSemester = semesters[semesterIndex]; // Get selected old semester

        String newSemester = oldSemester; // Initialize newSemester with old value
        String keepSemester; // Variable for user's choice to keep or change semester

        do { // Loop until valid Y/N input to keep semester
            keepSemester = MyLib.getValidYesNo("Do you want to keep the old semester '" + oldSemester + "'? (Y/N): ",
                    "Invalid input. Please enter 'Y' or 'N'."); // Prompt user
            if (!keepSemester.equalsIgnoreCase("Y") && !keepSemester.equalsIgnoreCase("N")) { // Validate input
                System.out.println("Invalid choice. Please try again."); // Warn invalid input
            }
        } while (!keepSemester.equalsIgnoreCase("Y") && !keepSemester.equalsIgnoreCase("N")); // Repeat if invalid

        if (keepSemester.equalsIgnoreCase("N")) { // If user wants to change semester
            int newCourseCount; // Counter for number of courses in new semester

            do { // Loop to ensure student has less than 3 courses in new semester
                newSemester = MyLib.getValidSemester("Enter new semester: ", 4); // Prompt for new semester input
                newCourseCount = 0; // Reset course count

                for (Student student : students) { // Iterate all students
                    if (student.getCode().equalsIgnoreCase(code) && student.getSemester().equalsIgnoreCase(newSemester)) {
                        newCourseCount++; // Count courses student has in new semester
                    }
                }

                if (newCourseCount >= 3) { // Check if limit exceeded
                    System.out.println("Student " + code + " has already registered 3 courses in semester " + newSemester + ". Please enter a different semester."); // Warn user
                }
            } while (newCourseCount >= 3); // Repeat if too many courses
        }

        int courseCount = 0; // Counter for unique courses found
        String[] courses = new String[tmpStudents.size()]; // Array to store unique courses

        for (Student student : tmpStudents) { // Iterate tmpStudents list
            if (student.getCode().equalsIgnoreCase(code) && student.getSemester().equalsIgnoreCase(oldSemester)) { // Match code and old semester
                boolean isNew = true; // Flag for new course

                for (int i = 0; i < courseCount; i++) { // Check for duplicates
                    if (courses[i] != null && courses[i].equals(student.getCourseName())) {
                        isNew = false; // Duplicate course found
                        break; // Stop checking
                    }
                }

                if (isNew) { // If course is new
                    courses[courseCount++] = student.getCourseName(); // Add course and increment count
                }
            }
        }

        if (courseCount == 0) { // If no courses found for semester
            System.out.println("No courses found for semester " + oldSemester + " of student ID " + code + ". Please add a course first."); // Inform user
            return; // Stop update
        }

        System.out.println("Available courses for " + oldSemester + ":"); // Show courses
        for (int i = 0; i < courseCount; i++) { // Iterate and print
            System.out.println((i + 1) + ". " + courses[i]);
        }

        int courseIndex; // Variable for selected course index

        do { // Loop until valid course selection
            courseIndex = MyLib.getInt("Select course to update (1 to " + courseCount + "): ",
                    "Invalid input! Please enter a valid number.", 1, courseCount) - 1; // Prompt user
            if (courseIndex < 0 || courseIndex >= courseCount) { // Validate
                System.out.println("Invalid course selection. Please try again."); // Warn invalid
            }
        } while (courseIndex < 0 || courseIndex >= courseCount); // Repeat until valid

        String oldCourse = courses[courseIndex]; // Get selected old course
        String newCourse = oldCourse; // Initialize newCourse with old course
        String keepCourse; // Variable for user's choice

        do { // Loop for valid Y/N to keep course
            keepCourse = MyLib.getValidYesNo("Do you want to keep the old course '" + oldCourse + "'? (Y/N): ",
                    "Invalid input! Please enter 'Y' or 'N'."); // Prompt user
            if (!keepCourse.equalsIgnoreCase("Y") && !keepCourse.equalsIgnoreCase("N")) { // Validate input
                System.out.println("Invalid choice. Please try again."); // Warn
            }
        } while (!keepCourse.equalsIgnoreCase("Y") && !keepCourse.equalsIgnoreCase("N")); // Repeat if invalid

        if (keepCourse.equalsIgnoreCase("N")) { // If user wants to change course
            boolean courseUpdated = false; // Flag to control loop
            do { // Loop until valid new course input without duplication
                while (true) {
                    newCourse = MyLib.getValidCourse("Enter new course: "); // Prompt new course
                    System.out.print("Enter new course: "); //enter a new course
                    if (newCourse.equalsIgnoreCase(oldCourse)) { //check if new course is same with old course
                        System.out.println(newCourse + " is already existed, please try again.");//print a msg
                    } else {
                        break; //if not, break the loop and continue the statement
                    }
                }

                boolean courseExistsInRecord = false; // Flag if course exists already

                for (Student student : students) { // Iterate all students
                    if (student.getCode().equalsIgnoreCase(code) && student.getSemester().equalsIgnoreCase(newSemester)
                            && student.getCourseName().equalsIgnoreCase(newCourse) && !student.getCourseName().equalsIgnoreCase(oldCourse)) {
                        courseExistsInRecord = true; // Found duplicate course
                        break; // Stop checking
                    }
                }

                if (courseExistsInRecord) { // If duplicate found
                    System.out.println("Students are not allowed to take 2 " + newCourse + " courses in semester " + newSemester + "."); // Warn user
                } else {
                    courseUpdated = true; // Valid new course input
                }
            } while (!courseUpdated); // Repeat if invalid
        }

        boolean willCauseDuplicate = false; // Flag to check if update causes duplicate record

        for (Student student : students) { // Check existing records for duplicate after update
            if (student.getCode().equalsIgnoreCase(code)
                    && student.getSemester().equalsIgnoreCase(newSemester)
                    && student.getCourseName().equalsIgnoreCase(newCourse)
                    && !(student.getSemester().equalsIgnoreCase(oldSemester) && student.getCourseName().equalsIgnoreCase(oldCourse))) {
                willCauseDuplicate = true; // Duplicate record would be created
                break; // Stop checking
            }
        }

        if (willCauseDuplicate) { // If duplicate would occur
            System.out.println("Cannot update! The student " + code + " already has the course " + newCourse
                    + " in semester " + newSemester + ". Please choose a different semester or course."); // Warn user
            return; // Stop update
        }

        for (Student student : students) { // Perform the update for matching student records
            if (student.getCode().equalsIgnoreCase(code) && student.getSemester().equalsIgnoreCase(oldSemester)
                    && student.getCourseName().equalsIgnoreCase(oldCourse)) {
                student.setSemester(newSemester); // Update semester
                student.setCourseName(newCourse); // Update course
            }
        }

        displaySearchResult(); // Show updated records
        System.out.println("--> Update successful."); // Inform success
        System.out.println(getInfo()); // Additional info or footer
    }

    /**
     * Deletes a specific student record selected by the user. It first verifies
     * that there are records to delete. Then prompts the user to select the
     * exact record number to delete. After confirmation, it removes the record
     * from the student list.
     *
     * @param code the student code to delete a record from
     */
    private void deleteStudentRecord(String code) {
        if (tmpStudents.isEmpty()) { // Check if any records exist for the student code
            System.out.println("No records found for student ID " + code + "."); // Inform user
            return; // Exit method
        }

        int recordCount = tmpStudents.size(); // Number of records found
        int recordIndex = MyLib.getInt("Select record number to delete (1 to " + recordCount + "): ",
                "Invalid input! Please enter a valid number.", 1, recordCount) - 1; // Ask user which record to delete, convert to zero-based index

        Student recordToDelete = tmpStudents.get(recordIndex); // Get the selected record

        // Ask user to confirm deletion
        if (MyLib.getValidYesNo("Are you sure you want to delete this record? (Y/N): ",
                "Invalid input. Please enter 'Y' or 'N'.").equalsIgnoreCase("Y")) {

            // Remove from main student list all records matching the code, semester, and course of the selected record
            // Lambda expression use removeIf case to delete elements(all thing of that student) in students
            // In parentheses have condition that an input have to followed
//            students.removeIf(student
//                    -> student.getCode().equalsIgnoreCase(recordToDelete.getCode())
//                    && student.getSemester().equalsIgnoreCase(recordToDelete.getSemester())
//                    && student.getCourseName().equalsIgnoreCase(recordToDelete.getCourseName()));
//
            for (int i = students.size() - 1; i >= 0; i--) {
                Student student = students.get(i);
                if (student.getCode().equalsIgnoreCase(recordToDelete.getCode())
                        && student.getSemester().equalsIgnoreCase(recordToDelete.getSemester())
                        && student.getCourseName().equalsIgnoreCase(recordToDelete.getCourseName())) {
                    students.remove(i); // Safely delete becase the loop check from start to end of the size
                }
            }

            findStudentsByCode(code); // Refresh tmpStudents with remaining records for the code

            System.out.println("Record deleted successfully."); // Confirm deletion
            System.out.println("List after deletion as requested by Student ID " + code + ":"); // Show updated list
            displayAllStudents(); // Display all students after deletion
            System.out.println(getInfo()); // Additional info or footer
        } else {
            System.out.println("--> Deletion canceled."); // Inform user cancellation
        }
    }

    /**
     * Generates and displays a report of student enrollments. If the student
     * list is empty, notifies the user that no report can be generated.
     */
    public void generateReport() {
        if (students.isEmpty()) { // Check if list empty
            System.out.println("The student list is empty. Cannot generate report."); // Inform user
            return; // Exit method
        }
        report(); // Generate and display report
    }
}
