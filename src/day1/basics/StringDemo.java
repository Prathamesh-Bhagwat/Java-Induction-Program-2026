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

        String student = new String("Prathamesh");

        System.out.println("Original String : "
                + studentName);

        System.out.println();

        // =========================================
        // Immutability
        // =========================================


        System.out.println("\n========== STRING IMMUTABILITY ==========");

        String name = "Java";

        System.out.println("Original String : " + name);

        name.concat(" Programming");

        System.out.println("After concat() : " + name);

        name = name.concat(" Programming");

        System.out.println("After Reassign : " + name);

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



        // =========================================
        // String Builder
        // =========================================

        System.out.println("\n========== STRING BUILDER ==========");

        StringBuilder sb = new StringBuilder("Java");

        System.out.println(sb);

        sb.append(" Programming");

        System.out.println(sb);

        sb.insert(4, " Core");

        System.out.println(sb);

        sb.replace(0, 4, "Python");

        System.out.println(sb);

        sb.delete(0, 7);

        System.out.println(sb);

        sb.reverse();

        System.out.println(sb);

    }
}