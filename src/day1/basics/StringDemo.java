package day1.basics;

public class StringDemo {

    public static void main(String[] args) {

        /*
         * STRING
         *
         * A String is a sequence of characters.
         *
         * Examples:
         * "Prathamesh"
         * "Hello World"
         * "Java Programming"
         */

        String studentName = "Prathamesh Bhagwat";

        System.out.println("Original String : "
                + studentName);

        System.out.println();

        // =========================================
        // LENGTH
        // =========================================

        System.out.println("Length : "
                + studentName.length());

        System.out.println();

        // =========================================
        // UPPER CASE
        // =========================================

        System.out.println("Upper Case : "
                + studentName.toUpperCase());

        System.out.println();

        // =========================================
        // LOWER CASE
        // =========================================

        System.out.println("Lower Case : "
                + studentName.toLowerCase());

        System.out.println();

        // =========================================
        // CHAR AT
        // =========================================

        System.out.println("First Character : "
                + studentName.charAt(0));

        System.out.println();

        // =========================================
        // CONTAINS
        // =========================================

        System.out.println("Contains 'Bhagwat' : "
                + studentName.contains("Bhagwat"));

        System.out.println();

        // =========================================
        // STARTS WITH
        // =========================================

        System.out.println("Starts With 'Pra' : "
                + studentName.startsWith("Pra"));

        System.out.println();

        // =========================================
        // ENDS WITH
        // =========================================

        System.out.println("Ends With 'wat' : "
                + studentName.endsWith("wat"));

        System.out.println();

        // =========================================
        // REPLACE
        // =========================================

        System.out.println("Replace Bhagwat With Patil");

        System.out.println(
                studentName.replace(
                        "Bhagwat",
                        "Patil"));

        System.out.println();

        // =========================================
        // SUBSTRING
        // =========================================

        System.out.println("Substring : "
                + studentName.substring(0, 10));

        System.out.println();

        // =========================================
        // TRIM
        // =========================================

        String city = "     Pune     ";

        System.out.println("Before Trim : "
                + city);

        System.out.println("After Trim : "
                + city.trim());

        System.out.println();

        // =========================================
        // EQUALS
        // =========================================

        String password1 = "Java123";
        String password2 = "Java123";

        System.out.println("Equals : "
                + password1.equals(password2));

    }
}