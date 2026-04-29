package com.codegnan.oop.inheritance;

//Abstract class
public abstract class BankAccount2 {
 protected int accountNumber;
 protected double balance;

 // Constructor
 public BankAccount2(int accountNumber, double balance) {
     this.accountNumber = accountNumber;
     this.balance = balance;
 }

 // Common method
 public void deposit(double amount) {
     balance += amount;
     System.out.println("Deposited: " + amount);
 }

 // Abstract method
 abstract void withdraw(double amount);

 // Display method
 public void display() {
     System.out.println("Account Number: " + accountNumber);
     System.out.println("Balance: " + balance);
 }
}

//SavingsAccount subclass
class SavingsAccount2 extends BankAccount2 {
 private final double MIN_BALANCE = 1000;

 public SavingsAccount(int accountNumber, double balance) {
     super(accountNumber, balance);
 }

 @Override
 void withdraw(double amount) {
     if (balance - amount >= MIN_BALANCE) {
         balance -= amount;
         System.out.println("Withdrawn from Savings: " + amount);
     } else {
         System.out.println("Cannot withdraw! Minimum balance of 1000 must be maintained.");
     }
 }
}

//CurrentAccount subclass
class CurrentAccount extends BankAccount {
 private final double OVERDRAFT_LIMIT = -5000;

 public CurrentAccount(int accountNumber, double balance) {
     super(accountNumber, balance);
 }

 @Override
 void withdraw(double amount) {
     if (balance - amount >= OVERDRAFT_LIMIT) {
         balance -= amount;
         System.out.println("Withdrawn from Current: " + amount);
     } else {
         System.out.println("Overdraft limit exceeded!");
     }
 }
}

//Main class
public class Demo {
 public static void main(String[] args) {

     // Savings Account Test
     SavingsAccount sa = new SavingsAccount(101, 5000);
     sa.display();
     sa.deposit(1000);
     sa.withdraw(4500);
     sa.display();

     System.out.println("----------------------");

     // Current Account Test
     CurrentAccount ca = new CurrentAccount(102, 2000);
     ca.display();
     ca.deposit(500);
     ca.withdraw(7000); // allowed till -5000
     ca.display();
 }
}