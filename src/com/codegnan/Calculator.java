package com.codegnan;

public class Calculator {
    
	public void addNumbers(int num1, int num2) {
		int result = num1+num2;
		System.out.println("Sum of two numbers: "+result);
		
	}
	
	public void addNumbers(int num1, int num2, int num3) {
		int result = num1+num2+num3;
		System.out.println("Sum of Three numbers: "+result);
	}
	
	public void totalMarksCalculator(int  marks1, int marks2) {
		System.out.println("Total Marks "+(marks1+marks2));

	}
	public void totalMarksCalculator(int marks1, int marks2, int marks3) {
		System.out.println("Total Marks "+(marks1+marks2+marks3));
	}
	
	public static void main(String[] args) {
		Calculator calculator = new Calculator();
		calculator.addNumbers(24336, 345);
	}
}
