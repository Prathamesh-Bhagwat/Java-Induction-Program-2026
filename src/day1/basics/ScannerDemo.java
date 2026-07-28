package day1.basics;

import java.util.Scanner;

public class ScannerDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // =========================================================
        // NORMAL INPUT
        // =========================================================

        System.out.println("========== STUDENT REGISTRATION ==========\n");

        System.out.print("Enter Student Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Age : ");
        int age = sc.nextInt();

        System.out.print("Enter Percentage : ");
        double percentage = sc.nextDouble();

        System.out.println("\n----- Student Details -----");
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Percentage : " + percentage);

        // =========================================================
        // ARRAY INPUT
        // =========================================================

        System.out.println("\n==========================================");
        System.out.println("ENTER MARKS OF 5 SUBJECTS");
        System.out.println("==========================================");

        int[] marks = new int[5];

        // Taking Array Input
        for (int i = 0; i < marks.length; i++) {

            System.out.print("Enter Marks of Subject " + (i + 1) + " : ");
            marks[i] = sc.nextInt();

        }

        // Display Array
        System.out.println("\n----- Subject Marks -----");

        int total = 0;

        for (int i = 0; i < marks.length; i++) {

            System.out.println("Subject " + (i + 1) + " : " + marks[i]);

            total += marks[i];

        }

        double average = (double) total / marks.length;

        System.out.println("\nTotal Marks : " + total);
        System.out.println("Average     : " + average);

        sc.close();
    }
}
