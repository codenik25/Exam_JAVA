// File: MainApp.java
import Calculation.Calculator; // Import the Calculator class from the Calculation package

public class MainApp {
    public static void main(String[] args) {
        Calculator calc = new Calculator(); // Create an object of the Calculator class

        int sum = calc.add(10, 5);
        System.out.println("Sum: " + sum); // Output: Sum: 15

        int difference = calc.subtract(20, 8);
        System.out.println("Difference: " + difference); // Output: Difference: 12
    }
}