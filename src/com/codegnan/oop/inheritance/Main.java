package com.codegnan.oop.inheritance;

public class Main {
	
	public static void main(String[] args) {
		System.out.println("================savings Account Test ==============");
		SavingsAccount2 sa = new SavingsAccount2("SA123",5000);
		
		sa.deposit(2000);
		sa.withDraw(3000);
		sa.withDraw(4000);
		
		System.out.println("=============Current Account ===============");
		CurrentAccount ca = new CurrentAccount("456Def",2000);
		ca.deposit(1000);//balance is 3000
		ca.withDraw(5000);
		ca.withDraw(4000);
		
	}

}