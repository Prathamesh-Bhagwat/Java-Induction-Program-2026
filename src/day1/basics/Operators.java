package day1.basics;

public class Operators {

    public static void main(String[] args) {

        int number1 = 20;
        int number2 = 10;

        // Arithmetic Operators

        System.out.println("Addition       : " + (number1 + number2));
        System.out.println("Subtraction    : " + (number1 - number2));
        System.out.println("Multiplication : " + (number1 * number2));
        System.out.println("Division       : " + (number1 / number2));
        System.out.println("Modulus        : " + (number1 % number2));

        System.out.println();

        // Relational Operators

        System.out.println("number1 > number2  : " + (number1 > number2));
        System.out.println("number1 < number2  : " + (number1 < number2));
        System.out.println("number1 == number2 : " + (number1 == number2));
        System.out.println("number1 != number2 : " + (number1 != number2));

        System.out.println();

        // Logical Operators

        boolean isStudent = true;
        boolean hasIDCard = true;

        System.out.println("Can Enter College : "
                + (isStudent && hasIDCard));

    }
}