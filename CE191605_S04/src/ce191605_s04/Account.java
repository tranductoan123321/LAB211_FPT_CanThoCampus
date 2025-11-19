/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_s04;

import java.util.Date;

/**
 * S04 Write a login function uses MD5 encryption for passwords (separate from
 * FPT Webmail software Project)
 *
 * @author Tran Duc Toan - CE191605 14/05/2025
 */
public class Account {

    private int id;             // Unique identifier for each account
    private String username;    // Username of the account
    private String password;    // Password stored as MD5 encrypted string
    private String name;        // Full name of the user
    private String phone;       // Phone number of the user
    private String email;       // Email address of the user
    private String address;     // Residential address of the user
    private Date dob;           // Date of birth of the user

    /**
     * Default constructor for Task class.
     *
     * Initializes a Task object with default values. Useful when creating an
     * empty account object to be set later.
     */
    public Account() {
    }

    /**
     * Constructor to create a new Task (user account) object.
     *
     * @param id Unique account id
     * @param username Username of the account
     * @param password Encrypted password (MD5)
     * @param name name
     * @param phone Phone number
     * @param email Email address
     * @param address Residential address
     * @param dob Date of birth
     */
    public Account(int id, String username, String password, String name, String phone, String email, String address, Date dob) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.dob = dob;
    }

    // Getters and setters for all fields
    /**
     * Get the account id.
     *
     * @return id of the account
     */
    public int getId() {
        return id;
    }

    /**
     * Get the username.
     *
     * @return username of the account
     */
    public String getUsername() {
        return username;
    }

    /**
     * Set the username.
     *
     * @param username new username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Get the encrypted password.
     *
     * @return password (MD5 encrypted)
     */
    public String getPassword() {
        return password;
    }

    /**
     * Set the encrypted password.
     *
     * @param password MD5 encrypted password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Get the full name of the user.
     *
     * @return full name
     */
    public String getName() {
        return name;
    }

    /**
     * Set the full name of the user.
     *
     * @param name full name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the phone number.
     *
     * @return phone number
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Set the phone number.
     *
     * @param phone phone number
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Get the email address.
     *
     * @return email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the email address.
     *
     * @param email email address
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the residential address.
     *
     * @return address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Set the residential address.
     *
     * @param address address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Get the date of birth.
     *
     * @return dob as Date object
     */
    public Date getDob() {
        return dob;
    }

    /**
     * Set the date of birth.
     *
     * @param dob date of birth
     */
    public void setDob(Date dob) {
        this.dob = dob;
    }
}
