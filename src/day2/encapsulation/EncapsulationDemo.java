package day2.encapsulation;

public class EncapsulationDemo {

    public static void main(String[] args) {

        BankAccount account =
                new BankAccount();

        /*
         * Setting Values
         */

        account.setAccountHolderName(
                "Rahul");

        account.setBalance(10000);

        /*
         * Display
         */

        account.displayAccountDetails();

        /*
         * Deposit
         */

        account.deposit(5000);

        /*
         * Withdraw
         */

        account.withdraw(3000);

        /*
         * Final Details
         */

        account.displayAccountDetails();

        /*
         * Getter Demo
         */

        System.out.println(
                "\nCurrent Balance : "
                        + account.getBalance());

    }
}