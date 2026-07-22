package day2.classobject;

public class ClassObjectDemo {

    public static void main(String[] args) {

        /*
         * =====================================
         * OBJECT 1
         * =====================================
         */

        Student student1 = new Student();

        student1.name = "Rahul";
        student1.age = 20;
        student1.cgpa = 8.5;

        /*
         * =====================================
         * OBJECT 2
         * =====================================
         */

        Student student2 = new Student();

        student2.name = "Priya";
        student2.age = 21;
        student2.cgpa = 9.2;

        /*
         * =====================================
         * DISPLAYING DATA
         * =====================================
         */

        student1.displayDetails();

        student2.displayDetails();

    }
}