package com.codegnan.oop.package2;

public class Main {
	public static void main(String[]args) {
		Person  Person = new Person("Lucky", 18);
		
		try {
			Person.checkEligibility(17);
		}
		catch(InvalidAgeException e) {
			System.out.println("Data is :" +e.getMessage());
		}
		

}
}