package com.codegnan.oop.package2;



public class Test {
	public static void main(String[]args) {
		
		BankAccount acc = new BankAccount(10000);
		try {
			acc.withdraw(14000);
		}
		catch(InsufficientBalanceException e) {
		System.out.println("Error:" + e.getMessage());
		
		}
		
		System.out.println("Transaction completed;");
	}

}
