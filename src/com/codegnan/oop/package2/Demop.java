package com.codegnan.oop.package2;

public class Demop {
	public static void main(String[]args) {
	try {	
		System.out.println("1");
		int result = 10/0;
		int arr[] = new int[3];
		arr[3]=30;
		System.out.println("2");
	} 
	 catch (ArithmeticException a) {
		    System.out.println("3");
	}
	catch(ArrayIndexOutOfBoundsException o) { //it is child class it should be top of the parent class
		System.out.println("4");
	}
	catch(Exception e) { //it is parent class it can handle all exception
		System.out.println("5");
	}
	finally {
		System.out.println("in finally");
	}
	


    

	
	
	

}
}

