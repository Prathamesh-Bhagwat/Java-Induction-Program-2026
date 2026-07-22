package day2.polymorphism;

public class PolymorphismDemo {

    public static void main(String[] args) {

        /*
         * Runtime Polymorphism
         */

        Animal animal;

        animal = new Dog();

        animal.sound();

        animal = new Cat();

        animal.sound();

    }
}