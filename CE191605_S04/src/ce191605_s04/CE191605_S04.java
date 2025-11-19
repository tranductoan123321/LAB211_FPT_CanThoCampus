/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_s04;

/**
 * S04 Write a login function uses MD5 encryption for passwords (separate from
 * FPT Webmail software Project)
 *
 * @author Tran Duc Toan - CE191605  14/05/2025
 */
public class CE191605_S04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Create an instance of Validate for input validation
        Validate check = new Validate();
        // Create an instance of Manager for user account management
        Manager manager = new Manager();

        // Infinite loop to keep the program running until the user exits
        while (true) {
            // Print the main menu options
            System.out.println("============ Login Program ========="); // Print menu title
            System.out.println("1. Add User"); // Option to add a user
            System.out.println("2. Login"); // Option to log in
            System.out.println("3) Exit"); // Option to exit the program

            // Prompt the user to select an option between 1 and 3
            int option = check.inputInt("Please choose one option: ", 1, 3);

            // Execute action based on user's choice
            switch (option) {
                case 1:
                    // Call method to add a new user account
                    manager.addAccountFromInput();
                    break;
                case 2:
                    // Call method to perform login
                    manager.loginProcess();
                    break;
                case 3:
                    // Exit the program immediately
                    System.exit(0);
            }
        }
    }
}
