package day2.thiskeyword;

public class Student {

    String name;
    int age;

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
            int age) {

        /*
         * Left Side -> Instance Variable
         * Right Side -> Local Variable
         */

        this.name = name;
        this.age = age;

    }

    /*
     * =====================================
     * CONSTRUCTOR CHAINING
     * =====================================
     */

    Student(String name) {

        this();

        this.name = name;

    }

    /*
     * =====================================
     * DISPLAY METHOD
     * =====================================
     */

    void displayDetails() {

        System.out.println(
                "\nName : " + name);

        System.out.println(
                "Age : " + age);

    }

}