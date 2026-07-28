package day2.SuperKeyword;

class Animal {

    String name = "Animal";
}

class Dog extends Animal {

    String name = "Dog";

    void display() {

        System.out.println("Child Variable  : " + name);
        System.out.println("Parent Variable : " + super.name);
    }
}

public class SuperVariableDemo {

    public static void main(String[] args) {

        Dog d = new Dog();
        d.display();

    }
}