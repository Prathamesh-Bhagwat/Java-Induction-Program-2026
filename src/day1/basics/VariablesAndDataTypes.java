package day1.basics;

public class VariablesAndDataTypes {

    public static void main(String[] args) {

        /*
         * VARIABLE:
         * A variable is a container used to store data.
         *
         * Syntax:
         * dataType variableName = value;
         */

        // =========================
        // INTEGER TYPES
        // =========================

        byte studentAge = 20;
        short employeeCount = 500;
        int population = 100000;
        long worldPopulation = 8000000000L;

        // =========================
        // DECIMAL TYPES
        // =========================

        float productPrice = 99.99f;
        double cgpa = 8.75;

        // =========================
        // CHARACTER TYPE
        // =========================

        char grade = 'A';

        // =========================
        // BOOLEAN TYPE
        // =========================

        boolean isPlaced = false;

        // =========================
        // NON-PRIMITIVE TYPE
        // =========================

        String studentName = "Prathamesh";

        // =========================
        // PRINTING VALUES
        // =========================

        System.out.println("----- INTEGER TYPES -----");
        System.out.println("Byte Value: " + studentAge);
        System.out.println("Short Value: " + employeeCount);
        System.out.println("Int Value: " + population);
        System.out.println("Long Value: " + worldPopulation);

        System.out.println();

        System.out.println("----- DECIMAL TYPES -----");
        System.out.println("Float Value: " + productPrice);
        System.out.println("Double Value: " + cgpa);

        System.out.println();

        System.out.println("----- CHARACTER TYPE -----");
        System.out.println("Grade: " + grade);

        System.out.println();

        System.out.println("----- BOOLEAN TYPE -----");
        System.out.println("Placed Status: " + isPlaced);

        System.out.println();

        System.out.println("----- STRING TYPE -----");
        System.out.println("Student Name: " + studentName);

    }
}