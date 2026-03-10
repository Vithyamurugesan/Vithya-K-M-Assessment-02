package javaassignment2;
import java.util.Scanner;
//Class Customer
class Customer {
    private int id;
    private String name;
    private char gender;

    Customer(int id, String name, char gender) {
        this.id = id;
        this.name = name;
        this.gender = gender;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public char getGender() {
        return gender;
    }

    public String toString() {
        return name + "(" + id + ")";
    }
}
//class Account
class Account {
    private int id;
    private Customer customer;
    private double balance;

    Account(int id, Customer customer, double balance) {
        this.id = id;
        this.customer = customer;
        this.balance = balance;
    }

    Account(int id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.balance = 0.0;
    }

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String toString() {
        return customer.toString() + " balance=$" + String.format("%.2f", balance);
    }

    public String getCustomerName() {
        return customer.getName();
    }

    public Account deposit(double amount) {
        balance += amount;
        return this;
    }

    public Account withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        } else {
            System.out.println("AMOUNT WITHDRAWN EXCEEDS THE CURRENT BALANCE!");
        }
        return this;
    }
}
//Main class
public class CustomerDetails {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("ACCOUNT DETAILS");

        System.out.print("ACCOUNT_ID: ");
        int accId = sc.nextInt();

        System.out.print("CUSTOMER_ID: ");
        int custId = sc.nextInt();

        sc.nextLine();

        System.out.print("CUSTOMER_NAME: ");
        String name = sc.nextLine();

        System.out.print("CUSTOMER_GENDER (M/F): ");
        char gender = sc.next().charAt(0);

        Customer c1 = new Customer(custId, name, gender);
        Account acc = new Account(accId, c1, 0.0);

        System.out.println("ACCOUNT_BALANCE: " + acc.getBalance());

        int option;

        do {
            System.out.println("\nPLEASE SELECT ONE OPTION FROM BELOW");
            System.out.println("1.WITHDRAW");
            System.out.println("2.DEPOSIT");
            System.out.println("3.CHECK BALANCE");
            System.out.println("4.EXIT");

            System.out.print("OPTION: ");
            option = sc.nextInt();

            switch (option) {

                case 1:
                    System.out.print("ENTER AMOUNT TO WITHDRAW: ");
                    double w = sc.nextDouble();
                    acc.withdraw(w);
                    break;

                case 2:
                    System.out.print("ENTER AMOUNT TO DEPOSIT: ");
                    double d = sc.nextDouble();
                    acc.deposit(d);
                    System.out.println("AMOUNT DEPOSITED SUCCESSFULLY!!");
                    break;

                case 3:
                    System.out.println("CURRENT BALANCE: " + acc.getBalance());
                    break;

                case 4:
                    System.out.println("THANK YOU FOR BANKING WITH US!!");
                    break;

                default:
                    System.out.println("INVALID OPTION");
            }

        } while (option != 4);

        sc.close();
    }
}
