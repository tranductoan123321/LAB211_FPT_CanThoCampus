/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ce191605_v01;

import java.io.*;
import java.util.*;

/**
 * V01 - Simulate ATM’s operation
 *
 * @author Tran Duc Toan - CE191605 10/6/20205
 */
/**
 * The Account class represents a user's bank account in the ATM system. It
 * contains information such as account ID, PIN, owner's name, balance, and
 * currency.
 */
public class Account {

    // Unique account ID (e.g., "A123")
    private String id;

    // PIN used for authentication
    private String pin;

    // Name of the account holder
    private String name;

    // Current balance of the account
    private double balance;

    // Currency type (e.g., "USD", "VND")
    private String currency;

    /**
     * Constructor to initialize a new Account with all details.
     *
     * @param id the account ID
     * @param pin the PIN for authentication
     * @param name the account holder's name
     * @param balance the starting balance
     * @param currency the currency type
     */
    public Account(String id, String pin, String name, double balance, String currency) {
        this.id = id;
        this.pin = pin;
        this.name = name;
        this.balance = balance;
        this.currency = currency;
    }

    /**
     * Sets the account ID.
     *
     * @param id The unique identifier for the account.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Sets the account PIN (Personal Identification Number).
     *
     * @param pin The secret code used for account authentication.
     */
    public void setPin(String pin) {
        this.pin = pin;
    }

    /**
     * Sets the account holder's name.
     *
     * @param name The full name of the account holder.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the currency type for the account.
     *
     * @param currency The currency code (e.g., USD, VND) used in the account.
     */
    public void setCurrency(String currency) {
        this.currency = currency;
    }

    /**
     * Returns the account ID.
     *
     * @return The unique identifier of the account.
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the account PIN.
     *
     * @return The PIN used for account authentication.
     */
    public String getPin() {
        return pin;
    }

    /**
     * Returns the account holder's name.
     *
     * @return The name of the account holder.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the current account balance.
     *
     * @return The balance of the account.
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Sets the account balance.
     *
     * @param balance The new balance to set for the account.
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Returns the currency type of the account.
     *
     * @return The currency code (e.g., USD, EUR) used in the account.
     */
    public String getCurrency() {
        return currency;
    }

    /**
     * Returns a string representation of the account. Format: id | pin | name |
     * balance | currency
     *
     * @return formatted string with account details
     */
    @Override
    public String toString() {
        return String.format("%s | %s | %s | %.3f | %s", id, pin, name, balance, currency);
    }
}
