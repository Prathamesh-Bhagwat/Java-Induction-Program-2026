package day2.constructor;

public class ConstructorDemo {

    public static void main(String[] args) {

        /*
         * =====================================
         * DEFAULT CONSTRUCTOR
         * =====================================
         */

        Student student1 =
                new Student();

        student1.displayDetails();

        /*
         * =====================================
         * PARAMETERIZED CONSTRUCTOR
         * =====================================
         */

        Student student2 =
                new Student(
                        "Rahul",
                        20,
                        8.5);

        student2.displayDetails();

        /*
         * =====================================
         * CONSTRUCTOR OVERLOADING
         * =====================================
         */

        Student student3 =
                new Student(
                        "Priya",
                        21);

        student3.displayDetails();

    }
}