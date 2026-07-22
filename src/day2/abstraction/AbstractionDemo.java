package day2.abstraction;

public class AbstractionDemo {

    public static void main(String[] args) {

        Vehicle vehicle =
                new Car();

        vehicle.start();

        vehicle.stop();

    }
}