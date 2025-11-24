/**
 * Java program to demonstrate Math.ceil() and Math.floor() method.
 */

package com.mymath;


/**
 * Main class.
 */
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating double values
        double number = 3.1;
        double number1 = 3.7;

        // Math.floor() rounds to nearest smaller integer
        System.out.println(Math.floor(number)); // Output: 3.0
        System.out.println(Math.floor(number1)); // Output: 3.0

        // Math.ceil() rounds to nearest greater integer
        System.out.println(Math.ceil(number)); // Output: 4.0
        System.out.println(Math.ceil(number1)); // Output: 4.0

        // Math.floor() is the same as -Math.ceil() from a number with another sign
        System.out.println(Math.floor(number) == -Math.ceil(-number)); // Output: true

    }
}