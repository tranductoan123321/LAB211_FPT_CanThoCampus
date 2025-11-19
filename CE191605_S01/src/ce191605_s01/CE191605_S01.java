/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_s01;



/**
 * S01 - Manage student
 *
 * @author Tran Duc Toan - CE191605 25/5/2025
 */
public class CE191605_S01 {

    /**
     * @param args the command line arguments
     */
    // The main method to run the student management program
    public static void main(String[] args) {
        StudentManagement manager = new StudentManagement();  // Create an instance of StudentManagement to handle operations
        int choice;  // Variable to store user's menu choice
        manager.loadFromFile(); // add to file before exit

        do {
            System.out.println("\nMenu:");  // Display the menu header
            System.out.println("1. Enter student list");  // Option 1: Input student list
            System.out.println("2. Look up student");  // Option 2: Search for a student by name
            System.out.println("3. Display student list");  // Option 3: Show all students
            System.out.println("4. Exit");  // Option 4: Exit the program
            System.out.print("Please choose menu (1–4): ");  // Prompt user to enter a menu choice
            choice = manager.getMenuChoice();  // Get user's choice via a method in StudentManagement

            switch (choice) {
                case 1:
                    manager.addStudent();  // Call method to add student(s) to the list
                    manager.saveToFile();  // Call method save file after add student
                    break;
                case 2:
                    manager.findStudentByName();  // Call method to search a student by their name
                    break;
                case 3:
                    manager.displayStudents();  // Call method to display all students
                    break;
                case 4:
                    System.out.println("Exiting program....");  // Notify user program is exiting
                    System.out.println("Thank you for using out device!");  // Thanks the user before exit
                    break;
            }
        } while (choice != 4);  // Repeat menu until user chooses to exit (choice 4)   
    }
}
