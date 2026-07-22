package day2.constructor;

public class Student {

    String name;
    int age;
    double cgpa;

    /*
     * =====================================
     * DEFAULT CONSTRUCTOR
     * =====================================
     */

    Student() {

        System.out.println(
                "Default Constructor Called");

    }

    /*
     * =====================================
     * PARAMETERIZED CONSTRUCTOR
     * =====================================
     */

    Student(String name,
            int age,
            double cgpa) {

        this.name = name;
        this.age = age;
        this.cgpa = cgpa;

    }

    /*
     * =====================================
     * CONSTRUCTOR OVERLOADING
     * =====================================
     */

    Student(String name,
            int age) {

        this.name = name;
        this.age = age;

    }

    /*
     * =====================================
     * DISPLAY METHOD
     * =====================================
     */

    public void displayDetails() {

        System.out.println("\nStudent Details");

        System.out.println(
                "Name : " + name);

        System.out.println(
                "Age : " + age);

        System.out.println(
                "CGPA : " + cgpa);

    }

}