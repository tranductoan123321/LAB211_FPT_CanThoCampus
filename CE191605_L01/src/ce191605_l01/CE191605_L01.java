/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_l01;

/**
 * L01 - Create a Java console program to manage students
 *
 * @author Tran Duc Toan - CE191605 18/05/2025
 */
public class CE191605_L01 {

    /**
     *
     * @param args the command line arguments
     */
    /**
     * Main method to run the program
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int option;

        // Create an instance of the StudentManagement class
        StudentManagement studentManagement = new StudentManagement();

        do {
            // Display the welcome message and menu options
            System.out.println("\n\tWELCOME TO STUDENT MANAGEMENT");//introduction
            System.out.println("1. Create");//create command
            System.out.println("2. Find and Sort");//find and sort command
            System.out.println("3. Update/Delete");//update or delete command
            System.out.println("4. Report");//report command
            System.out.println("5. Exit");//exit command

            // Get a valid menu choice from the user
            option = MyLib.getInt("\tPlease choose: ", "Invalid choice. Please enter a number between 1 and 5", 1,
                    5);

            switch (option) {
                case 1: // Create a new student
                    studentManagement.createStudent();
                    break;
                case 2: // Search and sort students
                    studentManagement.findAndSort();
                    break;
                case 3: // Update or delete a student record
                    studentManagement.updateOrDelete();
                    break;
                case 4: // Generate a report of student enrollments
                    studentManagement.generateReport();
                    break;
                case 5: // Exit the program
                    System.out.println("Exit the program...");
                    System.out.println("Thank you for using Student Management!");
                    MyLib.closeScanner();
                    break;
                default:
                    System.out.println("Invalid choice, please choose again between 1 to 5.");

            }
        } while (option != 5); //if option != 5, run the loop again
    }

}
