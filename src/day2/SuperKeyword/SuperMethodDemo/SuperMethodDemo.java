package day2.SuperKeyword.SuperMethodDemo;

class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {

    void sound() {
        System.out.println("Dog barks");
    }

    void display() {

        System.out.println("Calling Child Method");
        sound();

        System.out.println("Calling Parent Method");
        super.sound();

    }
}

public class SuperMethodDemo {

    public static void main(String[] args) {

        Dog dog = new Dog();

        dog.display();

    }
}