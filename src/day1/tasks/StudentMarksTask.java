package day1.tasks;

import java.util.Scanner;

public class StudentMarksTask {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];
        int total = 0;
        int highest;

        System.out.println("========== STUDENT MARKS ==========\n");

        // Taking Input
        for (int i = 0; i < marks.length; i++) {

            System.out.print("Enter Marks of Subject " + (i + 1) + " : ");
            marks[i] = sc.nextInt();

        }

        // Assume first element is highest
        highest = marks[0];

        // Calculate Total and Highest
        for (int i = 0; i < marks.length; i++) {

            total += marks[i];

            if (marks[i] > highest) {

                highest = marks[i];

            }
        }

        double average = (double) total / marks.length;

        System.out.println("\n========== RESULT ==========");

        System.out.println("Total Marks   : " + total);
        System.out.println("Average Marks : " + average);
        System.out.println("Highest Marks : " + highest);

        sc.close();
    }
}
