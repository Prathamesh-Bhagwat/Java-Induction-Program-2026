package day2.abstraction;

public abstract class Vehicle {

    /*
     * Abstract Method
     */

    public abstract void start();

    /*
     * Normal Method
     */

    public void stop() {

        System.out.println(
                "Vehicle Stopped");

    }

}