package day2.inheritance;

public class InheritanceDemo {

    public static void main(String[] args) {

        System.out.println(
                "===== DOG OBJECT =====");

        Dog dog = new Dog();

        dog.eat();

        dog.sleep();

        dog.bark();

        System.out.println();

        System.out.println(
                "===== CAT OBJECT =====");

        Cat cat = new Cat();

        cat.eat();

        cat.sleep();

        cat.meow();

    }
}