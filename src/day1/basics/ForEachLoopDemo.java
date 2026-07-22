package day1.basics;

public class ForEachLoopDemo {

    public static void main(String[] args) {

        /*
         * FOR-EACH LOOP
         *
         * Used to access each element of an array one by one.
         *
         * Syntax:
         *
         * for(dataType variable : collection){
         *      // code
         * }
         */

        int[] marks = {85, 90, 78, 92, 88};

        System.out.println("Student Marks:");

        for (int mark : marks) {

            System.out.println(mark);

        }

    }
}