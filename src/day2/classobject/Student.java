package day2.classobject;

public class Student {

    /*
     * =====================================
     * INSTANCE VARIABLES
     * =====================================
     */

    String name;
    int age;
    double cgpa;

    /*
     * =====================================
     * METHOD
     * =====================================
     */

    public void displayDetails() {

        System.out.println("\nStudent Details");

        System.out.println("Name : " + name);

        System.out.println("Age : " + age);

        System.out.println("CGPA : " + cgpa);

    }

}