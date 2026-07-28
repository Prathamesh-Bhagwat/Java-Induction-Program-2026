package day2.StaticKeyword;

class Student {

    // ================= Static Variable =================
    static String college = "Ajeenkya D.Y.Patil ";

    // Instance Variables
    String name;
    int rollNo;

    // Constructor
    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    // Instance Method
    void display() {
        System.out.println("---------------------------");
        System.out.println("Name    : " + name);
        System.out.println("Roll No : " + rollNo);
        System.out.println("College : " + college);
    }

    // Static Method
    static void changeCollege(String newCollege) {
        college = newCollege;
        System.out.println("\nCollege Changed Successfully!\n");
    }

    // Static Block
    static {
        System.out.println("Static Block Executed");
        System.out.println("College Management System Started\n");
    }

    // Static Nested Class
    static class CollegeInfo {

        void showInfo() {
            System.out.println("Static Nested Class");
            System.out.println("Welcome to " + Student.college);
        }
    }
}

public class StaticDemo {

    public static void main(String[] args) {

        System.out.println("========= STATIC KEYWORD DEMO =========\n");

        // Creating Objects
        Student s1 = new Student("Rahul", 101);
        Student s2 = new Student("Priya", 102);
        Student s3 = new Student("Amit", 103);

        System.out.println("Before Changing College");

        s1.display();
        s2.display();
        s3.display();

        // Calling Static Method
        Student.changeCollege("Savitribai Phule Pune University");

        System.out.println("After Changing College");

        s1.display();
        s2.display();
        s3.display();

        // Accessing Static Variable
        System.out.println("\nAccessing Static Variable Directly");
        System.out.println(Student.college);

        // Static Nested Class
        System.out.println("\nUsing Static Nested Class");

        Student.CollegeInfo info = new Student.CollegeInfo();
        info.showInfo();
    }
}
