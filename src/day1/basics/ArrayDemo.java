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


        // ==================== SHALLOW COPY ====================

        System.out.println("\n==================== SHALLOW COPY ====================");

        int[] original = {10, 20, 30, 40, 50};

        // Both variables point to the SAME array
        int[] shallowCopy = original;

        System.out.println("Before Modification");
        System.out.println("Original     : " + Arrays.toString(original));
        System.out.println("Shallow Copy : " + Arrays.toString(shallowCopy));

        // Modify shallow copy
        shallowCopy[0] = 999;

        System.out.println("\nAfter Modifying Shallow Copy");

        System.out.println("Original     : " + Arrays.toString(original));
        System.out.println("Shallow Copy : " + Arrays.toString(shallowCopy));

        System.out.println("\nExplanation:");
        System.out.println("Both variables point to the SAME array in memory.");

        // ==================== DEEP COPY USING LOOP ====================

        System.out.println("\n==================== DEEP COPY (LOOP) ====================");

        int[] source = {10, 20, 30, 40, 50};

        int[] deepCopy = new int[source.length];

        for (int i = 0; i < source.length; i++) {
            deepCopy[i] = source[i];
        }

        deepCopy[0] = 888;

        System.out.println("Original : " + Arrays.toString(source));
        System.out.println("Deep Copy: " + Arrays.toString(deepCopy));

        System.out.println("\nExplanation:");
        System.out.println("A NEW array is created, so changes do not affect the original.");

    }
}