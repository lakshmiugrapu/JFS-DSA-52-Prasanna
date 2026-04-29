package com.codegnan.oop.inheritance;

public class SavingsAccount extends BankAccount {
//	String accountNumber;
//	String accountHolderName;
//	double balance;
	double interestRate = 5;
	
	public SavingsAccount(String accountNumber,String accountHolderName,double balance) {
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
	}
	public void displayAccountDetails() {
		System.out.println("Accounnt Number: "+accountNumber);
		System.out.println("Account Holder Name: "+accountHolderName);
		System.out.println("Balance: "+balance);
        System.out.println("Interest Rate: "+interestRate);
	}
	
	
	void deposit(double amount) {
		balance = balance+amount;
	}
	void withdraw(double amount) {
		balance = balance-amount;
	}
	void addInterest() {
		double interest = balance * interestRate/100;
		balance = balance+interest;
		System.out.println("Interest added: "+interest);

}


}

