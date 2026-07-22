package day1.basics;

public class IfElseDemo {

    public static void main(String[] args) {

        /*
         * CONDITIONAL STATEMENTS
         *
         * Used when we want the program to make decisions.
         *
         * Real Life Example:
         * If age >= 18 -> Eligible to Vote
         * Else -> Not Eligible
         */

        System.out.println("===== IF STATEMENT =====");

        int age = 20;

        if (age >= 18) {
            System.out.println("Eligible To Vote");
        }

        System.out.println();

        /*
         * IF - ELSE
         */

        System.out.println("===== IF ELSE STATEMENT =====");

        int marks = 35;

        if (marks >= 40) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        System.out.println();

        /*
         * ELSE IF LADDER
         */

        System.out.println("===== ELSE IF LADDER =====");

        int percentage = 78;

        if (percentage >= 90) {
            System.out.println("Grade A");
        } else if (percentage >= 75) {
            System.out.println("Grade B");
        } else if (percentage >= 60) {
            System.out.println("Grade C");
        } else if (percentage >= 40) {
            System.out.println("Grade D");
        } else {
            System.out.println("Fail");
        }

        System.out.println();

        /*
         * NESTED IF
         *
         * One if inside another if
         */

        System.out.println("===== NESTED IF =====");

        boolean hasAadhaar = true;
        int citizenAge = 22;

        if (hasAadhaar) {

            if (citizenAge >= 18) {
                System.out.println("Eligible For Voting");
            } else {
                System.out.println("Age Less Than 18");
            }

        } else {
            System.out.println("Aadhaar Card Required");
        }

    }
}