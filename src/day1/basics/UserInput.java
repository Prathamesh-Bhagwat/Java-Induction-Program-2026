package day1.basics;

import java.util.Scanner;

public class UserInput {

    public static void main(String[] args) {

        /*
         * USER INPUT IN JAVA
         *
         * Scanner class is used to take input from the user.
         */

        Scanner scanner = new Scanner(System.in);

        // Taking String Input
        System.out.print("Enter Your Name: ");
        String studentName = scanner.nextLine();

        // Taking Integer Input
        System.out.print("Enter Your Age: ");
        int studentAge = scanner.nextInt();

        // Taking Double Input
        System.out.print("Enter Your CGPA: ");
        double studentCGPA = scanner.nextDouble();

        // Displaying Data
        System.out.println("\n===== STUDENT DETAILS =====");

        System.out.println("Name : " + studentName);
        System.out.println("Age  : " + studentAge);
        System.out.println("CGPA : " + studentCGPA);

        scanner.close();
    }
}