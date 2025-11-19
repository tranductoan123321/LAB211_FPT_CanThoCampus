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
public class Student {

    private String code;  // Student code or ID
    private String name;  // Student's full name
    private String dob;   // Date of birth (as String, e.g., "dd/MM/yyyy")
    private double point; // Student's learning point or grade

    /**
     * Default constructor for Student class. Initializes a student object with
     * default values.
     */
    public Student() {
    }

    /**
     * Parameterized constructor for Student class. Initializes a student object
     * with specific values.
     *
     * @param code the student code
     * @param name the student name
     * @param dob the date of birth
     * @param point the learning point
     */
    public Student(String code, String name, String dob, double point) {
        this.code = code;   // Assign the student code to the instance variable
        this.name = name;   // Assign the student name to the instance variable
        this.dob = dob;     // Assign the date of birth to the instance variable
        this.point = point; // Assign the learning point to the instance variable
    }

    /**
     * Gets the student code.
     *
     * @return the student code
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the student code.
     *
     * @param code the student code to set
     */
    public void setCode(String code) {
        this.code = code; // Update the student code with the given value
    }

    /**
     * Gets the student name.
     *
     * @return the student name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the student name.
     *
     * @param name the student name to set
     */
    public void setName(String name) {
        this.name = name; // Update the student name with the given value
    }

    /**
     * Gets the date of birth.
     *
     * @return the date of birth
     */
    public String getDob() {
        return dob;
    }

    /**
     * Sets the date of birth.
     *
     * @param dob the date of birth to set
     */
    public void setDob(String dob) {
        this.dob = dob; // Update the date of birth with the given value
    }

    /**
     * Gets the learning point.
     *
     * @return the learning point
     */
    public double getPoint() {
        return point;
    }

    /**
     * Sets the learning point.
     *
     * @param point the learning point to set
     */
    public void setPoint(double point) {
        this.point = point; // Update the learning point with the given value
    }

    /**
     * Displays student details to the console.
     */
    public void display() {
        System.out.println("Student code: " + code);    // Display the student code
        System.out.println("Student name: " + name);    // Display the student name
        System.out.println("Date of birth: " + dob);    // Display the date of birth
        System.out.println("Learning point: " + point); // Display the learning point
    }

    public String toTextFormat() {
        return "Student code: " + code + "\n" +
               "Student name: " + name + "\n" +
               "Date of birth: " + dob + "\n" +
               "Learning point: " + point + "\n" +
               "#\n"; // Mark-point
    }
}
