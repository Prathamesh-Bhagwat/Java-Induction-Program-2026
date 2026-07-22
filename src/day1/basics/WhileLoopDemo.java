package day1.basics;

public class WhileLoopDemo {

    public static void main(String[] args) {

        /*
         * =====================================
         * WHILE LOOP
         * =====================================
         *
         * Used when we don't know exactly
         * how many times the loop will run.
         *
         * Syntax:
         *
         * while(condition){
         *      code;
         * }
         */

        System.out.println("===== WHILE LOOP =====");

        int number = 1;

        while (number <= 5) {

            System.out.println(number);

            number++;
        }

        System.out.println();


        /*
         * =====================================
         * DO WHILE LOOP
         * =====================================
         *
         * Used when we want the code to run
         * at least once.
         *
         * Syntax:
         *
         * do{
         *      code;
         * }while(condition);
         */

        System.out.println("===== DO WHILE LOOP =====");

        int count = 1;

        do {

            System.out.println(count);

            count++;

        } while (count <= 5);

    }
}