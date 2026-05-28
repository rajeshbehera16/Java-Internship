// Define a class called Account that holds account number, name of the person and balance. This class should have mechanism to perform deposit, withdraw and display the current balance. If the withdraw amount is more than balance then it must display "insufficient funds" otherwise the transaction will occur.  Create at least one object of Account class in ATM class and display the final balance.

import java.util.Scanner;
class Account {
    String accountNumber;
    String name;
    double balance;
    public Account(String accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }
    public void deposit(double amount) {
        balance += amount;  
        System.out.println("Amount deposited: ₹" + amount);
    }
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient funds. Withdrawal failed.");
        } else {
            balance -= amount;
            System.out.println("Amount withdrawn: ₹" + amount);
        }
    }
    public void displayBalance() {
        System.out.println("Current balance: ₹" + balance);
    }
}
public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account number: ");
        String accountNumber = sc.nextLine();
        System.out.print("Enter account holder's name: ");
        String name = sc.nextLine();
        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();
        Account account = new Account(accountNumber, name, balance);
        System.out.print("Enter amount to deposit: ");
        double depositAmount = sc.nextDouble();
        account.deposit(depositAmount);
        System.out.print("Enter amount to withdraw: ");
        double withdrawAmount = sc.nextDouble();
        account.withdraw(withdrawAmount);
        account.displayBalance();
        sc.close();
    }
}
