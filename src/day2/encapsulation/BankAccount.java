package day2.encapsulation;

public class BankAccount {

    /*
     * =====================================
     * PRIVATE DATA MEMBERS
     * =====================================
     */

    private String accountHolderName;

    private double balance;

    /*
     * =====================================
     * SETTER METHODS
     * =====================================
     */

    public void setAccountHolderName(
            String accountHolderName) {

        this.accountHolderName =
                accountHolderName;

    }

    public void setBalance(
            double balance) {

        if (balance >= 0) {

            this.balance = balance;

        } else {

            System.out.println(
                    "Balance Cannot Be Negative");

        }

    }

    /*
     * =====================================
     * GETTER METHODS
     * =====================================
     */

    public String getAccountHolderName() {

        return accountHolderName;

    }

    public double getBalance() {

        return balance;

    }

    /*
     * =====================================
     * BUSINESS METHODS
     * =====================================
     */

    public void deposit(
            double amount) {

        balance = balance + amount;

        System.out.println(
                amount + " Deposited");

    }

    public void withdraw(
            double amount) {

        if (amount <= balance) {

            balance = balance - amount;

            System.out.println(
                    amount + " Withdrawn");

        } else {

            System.out.println(
                    "Insufficient Balance");

        }

    }

    /*
     * =====================================
     * DISPLAY DETAILS
     * =====================================
     */

    public void displayAccountDetails() {

        System.out.println(
                "\nAccount Holder : "
                        + accountHolderName);

        System.out.println(
                "Balance : "
                        + balance);

    }

}