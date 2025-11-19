package ce191605_s04;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

/**
 * S04 Write a login function uses MD5 encryption for passwords (separate from
 * FPT Webmail software Project)
 *
 * @author Tran Duc Toan - CE191605 14/05/2025
 */
public class Manager {

    private List<Account> accounts = new ArrayList<>();
    private Validate check = new Validate();
    private int autoIncrementId = 1;

    public void addAccountFromInput() {
        try {
            String username;
            while (true) {
                username = check.inputUsername();
                if (isExist(username)) {
                    System.out.println("Username already exists. Try another.");
                } else {
                    break;
                }
            }

            String password = check.inputPassword();
            String name = check.inputName();
            String phone = check.inputPhoneNumber();
            String email = check.inputEmail();
            String address = check.inputAddress();
            Date dob = check.inputDate("DOB: ");

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String dobStr = sdf.format(dob);

            int id = addAccount(username, password, name, phone, email, address, dobStr);
            System.out.println("User added successfully with ID: " + id);

        } catch (Exception e) {
            System.out.println("Error adding user: " + e.getMessage());
        }
    }

    public int addAccount(String username, String password, String name, String phone,
            String email, String address, String dob) throws Exception {

        String encryptedPass = Validate.toMD5(password);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date dobDate = sdf.parse(dob);
        int id = autoIncrementId++;

        Account user = new Account(id, username, encryptedPass, name, phone, email, address, dobDate);
        accounts.add(user);

        return id;
    }

    public Boolean login(String username, String password) {
        try {
            String encryptedPass = Validate.toMD5(password);
            for (Account t : accounts) {
                if (t.getUsername().equals(username) && t.getPassword().equals(encryptedPass)) {
                    return true;
                }
            }
        } catch (Exception e) {
            System.out.println("Error during login: " + e.getMessage());
        }
        return false;
    }

    public void loginProcess() {
        String username = check.inputUsername();
        String password = check.inputPassword();

        boolean isloggedIn = login(username, password);

        if (isloggedIn) {
            try {
                String encryptedPass = Validate.toMD5(password);
                Account loggedInUser = null;

                for (Account t : accounts) {
                    if (t.getUsername().equals(username) && t.getPassword().equals(encryptedPass)) {
                        loggedInUser = t;
                        break;
                    }
                }

                if (loggedInUser != null) {
                    System.out.println("Login successful. Your ID is: " + loggedInUser.getId());
                    Scanner scanner = new Scanner(System.in);
                    String choice;

                    do {
                        System.out.print("Hi " + loggedInUser.getName() + ", do you want to change password now? Y/N: ");
                        choice = scanner.nextLine().trim();
                        if (!choice.equalsIgnoreCase("Y") && !choice.equalsIgnoreCase("N")) {
                            System.out.println("Please enter Y or N!");
                        }
                    } while (!choice.equalsIgnoreCase("Y") && !choice.equalsIgnoreCase("N"));

                    if (choice.equalsIgnoreCase("Y")) {
                        System.out.print("Old password: ");
                        String oldPass = scanner.nextLine();
                        String encryptedOldPass = Validate.toMD5(oldPass);

                        if (!loggedInUser.getPassword().equals(encryptedOldPass)) {
                            System.out.println("Incorrect old password.");
                            return;
                        }

                        String newPass, reNewPass;

                        while (true) {
                            System.out.print("New password: ");
                            newPass = scanner.nextLine();

                            System.out.print("Re-enter new password: ");
                            reNewPass = scanner.nextLine();

                            if (!newPass.equals(reNewPass)) {
                                System.out.println("Passwords do not match. Try again.");
                            } else if (Validate.toMD5(newPass).equals(loggedInUser.getPassword())) {
                                System.out.println("New password must be different from the old password. Try again.");
                            } else {
                                break;
                            }
                        }

                        String encryptedNewPass = Validate.toMD5(newPass);
                        loggedInUser.setPassword(encryptedNewPass);
                        System.out.println("Password changed successfully!");
                    }

                } else {
                    System.out.println("Login failed. Invalid username or password.");
                }

            } catch (Exception e) {
                System.out.println("Error during login: " + e.getMessage());
            }

        } else {
            System.out.println("Login failed. Invalid username or password.");
        }
    }

    private boolean isExist(String username) {
        for (Account t : accounts) {
            if (t.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }
}
