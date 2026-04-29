package com.codegnan.oop.inheritance;

public class BankAccount {
	public long accountNumber;
	public String accountHolderName;
	public String accountType;
	public double balance;
	
	public void display(double amount) {
		if(amount>0) {
			balance+=amount;
			//balance=balance+amount;
			System.out.println("Deposited Rs."+amount);
		}else{
			System.out.println("Error:Deposit amount must be positive");
		}
	}
	public void withdraw(double amount) {
		if(amount<=0) {
			System.out.println("Error:Insufficient funds");
		}else {
			balance-=amount;
			//balance=balance-amount;
			
		}
		
	}
	
	public void display() {
		System.out.println("==========================");
		System.out.println("  ACCOUNT STATEMENT  ");
		System.out.println("==========================");
		System.out.println("Account Number:"+accountNumber);
		System.out.println("Account Holder name:"+accountHolderName);
		System.out.println("Account Type:"+accountType);
		System.out.println("Balanace:"+balance);
		System.out.println("==========================");
		System.out.println();
	}
	public static void main(String[] args) {
		BankAccount b1=new BankAccount();
		b1.accountHolder="Archana";
		b1.accountNumber=759871408;
		b1.accountType="Canara";
		b1.balance=50000.00;
		b1.display();
		
		BankAccount b2=new BankAccount();
		b2.accountHolder="HariKrishna";
		b2.accountNumber=1234567;
		b2.accountType="SBI";
		b2.balance=70000.00;
		b2.display();
		
		BankAccount b3=new BankAccount();
		b3.display();
		
		
	}
}