package day1.basics;

import java.util.Arrays;

public class ArrayDemo {

    public static void main(String[] args) {

        /*
         * ARRAY
         *
         * An array is a collection of similar type of data.
         *
         * Example:
         * Instead of creating 5 variables
         *
         * int mark1 = 85;
         * int mark2 = 90;
         * int mark3 = 78;
         *
         * We can use an array.
         */

        // =========================================
        // ARRAY DECLARATION & INITIALIZATION
        // =========================================

        int[] marks = {85, 90, 78, 92, 88};

        System.out.println("Complete Array:");
        System.out.println(Arrays.toString(marks));

        System.out.println();

        // =========================================
        // ACCESSING ELEMENTS
        // =========================================

        System.out.println("First Element : " + marks[0]);
        System.out.println("Second Element: " + marks[1]);
        System.out.println("Last Element  : " + marks[4]);

        System.out.println();

        // =========================================
        // UPDATING ELEMENTS
        // =========================================

        marks[2] = 95;

        System.out.println("After Updating Index 2:");
        System.out.println(Arrays.toString(marks));

        System.out.println();

        // =========================================
        // ARRAY LENGTH
        // =========================================

        System.out.println("Array Length: "
                + marks.length);

        System.out.println();

        // =========================================
        // TRAVERSING USING FOR LOOP
        // =========================================

        System.out.println("Using For Loop:");

        for (int index = 0;
             index < marks.length;
             index++) {

            System.out.println(
                    "Index "
                            + index
                            + " -> "
                            + marks[index]);
        }

        System.out.println();

        // =========================================
        // TRAVERSING USING FOR EACH LOOP
        // =========================================

        System.out.println("Using For Each Loop:");

        for (int mark : marks) {

            System.out.println(mark);

        }

        System.out.println();

        // =========================================
        // SUM OF ARRAY ELEMENTS
        // =========================================

        int sum = 0;

        for (int mark : marks) {

            sum = sum + mark;

        }

        System.out.println("Total Marks = " + sum);

        System.out.println();

        // =========================================
        // MAXIMUM ELEMENT
        // =========================================

        int maximum = marks[0];

        for (int mark : marks) {

            if (mark > maximum) {

                maximum = mark;

            }
        }

        System.out.println("Highest Marks = "
                + maximum);

        System.out.println();

        // =========================================
        // MINIMUM ELEMENT
        // =========================================

        int minimum = marks[0];

        for (int mark : marks) {

            if (mark < minimum) {

                minimum = mark;

            }
        }

        System.out.println("Lowest Marks = "
                + minimum);

    }
}