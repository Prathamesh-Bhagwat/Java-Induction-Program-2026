package day1.tasks;

import java.util.Scanner;

public class ReverseStringTask {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String : ");

        String text = sc.nextLine();

        String reverse = "";

        for (int i = text.length() - 1; i >= 0; i--) {

            reverse += text.charAt(i);

        }

        System.out.println("\nOriginal String : " + text);
        System.out.println("Reversed String : " + reverse);

        sc.close();
    }
}