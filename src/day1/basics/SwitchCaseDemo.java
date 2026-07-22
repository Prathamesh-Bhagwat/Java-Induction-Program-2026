package day1.basics;

public class SwitchCaseDemo {

    public static void main(String[] args) {

        /*
         * SWITCH CASE
         *
         * Used when we have multiple fixed choices.
         *
         * Syntax:
         *
         * switch(variable){
         *     case value:
         *         code;
         *         break;
         *
         *     default:
         *         code;
         * }
         */

        int dayNumber = 3;

        switch (dayNumber) {

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
                break;

            default:
                System.out.println("Invalid Day Number");
        }

    }
}