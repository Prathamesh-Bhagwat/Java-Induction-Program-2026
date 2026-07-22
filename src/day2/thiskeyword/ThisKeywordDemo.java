package day2.thiskeyword;

public class ThisKeywordDemo {

    public static void main(String[] args) {

        /*
         * =====================================
         * PARAMETERIZED CONSTRUCTOR
         * =====================================
         */

        Student student1 =
                new Student(
                        "Rahul",
                        20);

        student1.displayDetails();

        /*
         * =====================================
         * CONSTRUCTOR CHAINING
         * =====================================
         */

        Student student2 =
                new Student(
                        "Priya");

        student2.displayDetails();

    }
}