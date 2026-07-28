package day2.methods;
import java.util.Arrays;

public class MethodsDemo {
    // ------------------------------------------------------------
    // 1. Simple Method (No Parameters, No Return Type)
    // ------------------------------------------------------------
    static void welcomeMessage() {
        System.out.println("Welcome to Java Programming!");
    }

    // ------------------------------------------------------------
    // 2. Method with Parameters
    // ------------------------------------------------------------
    static void greet(String name) {
        System.out.println("Hello, " + name);
    }

    // ------------------------------------------------------------
    // 3. Method with Return Type
    // ------------------------------------------------------------
    static int add(int a, int b) {
        return a + b;
    }

    // ------------------------------------------------------------
    // 4. Method Returning String
    // ------------------------------------------------------------
    static String getCollegeName() {
        return "G S Moze College of Engineering";
    }

    // ------------------------------------------------------------
    // 5. Method Returning Boolean
    // ------------------------------------------------------------
    static boolean isEligible(int age) {
        return age >= 18;
    }

    // ------------------------------------------------------------
    // 6. Method Calling Another Method
    // ------------------------------------------------------------
    static void introduction() {
        welcomeMessage();
        greet("Prathamesh");
    }

    // ------------------------------------------------------------
    // 7. Method Overloading
    // ------------------------------------------------------------
    static int multiply(int a, int b) {
        return a * b;
    }

    static int multiply(int a, int b, int c) {
        return a * b * c;
    }

    // ------------------------------------------------------------
    // 8. Pass by Value Example
    // ------------------------------------------------------------
    static void changeNumber(int number) {
        number = 100;
        System.out.println("Inside Method : " + number);
    }

    // ------------------------------------------------------------
    // 9. Passing Arrays to Methods
    // ------------------------------------------------------------
    static void printArray(int[] arr) {

        System.out.println("Array Elements:");

        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println();
    }

    // ------------------------------------------------------------
    // 10. Modifying Array
    // ------------------------------------------------------------
    static void modifyArray(int[] arr) {
        arr[0] = 999;
    }

    // ------------------------------------------------------------
    // 11. Calculate Sum
    // ------------------------------------------------------------
    static int sumArray(int[] arr) {

        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        return sum;
    }

    // ------------------------------------------------------------
    // Main Method
    // ------------------------------------------------------------
    public static void main(String[] args) {

        System.out.println("=========== JAVA METHODS DEMO ===========");

        // 1
        welcomeMessage();

        System.out.println();

        // 2
        greet("Rahul");

        System.out.println();

        // 3
        int result = add(10, 20);
        System.out.println("Addition = " + result);

        System.out.println();

        // 4
        String college = getCollegeName();
        System.out.println(college);

        System.out.println();

        // 5
        System.out.println("Age 19 Eligible? " + isEligible(19));
        System.out.println("Age 15 Eligible? " + isEligible(15));

        System.out.println();

        // 6
        introduction();

        System.out.println();

        // 7
        System.out.println("Multiply (2 Numbers): " + multiply(5, 4));
        System.out.println("Multiply (3 Numbers): " + multiply(2, 3, 4));

        System.out.println();

        // 8 PASS BY VALUE
        int number = 50;

        System.out.println("Before Method : " + number);

        changeNumber(number);

        System.out.println("After Method : " + number);

        System.out.println();

        // 9 Arrays
        int[] marks = {70, 80, 90, 95};

        printArray(marks);

        System.out.println();

        // 10 Modify Array
        System.out.println("Before Modification : " + Arrays.toString(marks));

        modifyArray(marks);

        System.out.println("After Modification : " + Arrays.toString(marks));

        System.out.println();

        // 11 Sum Array
        System.out.println("Sum = " + sumArray(marks));

    }
}
