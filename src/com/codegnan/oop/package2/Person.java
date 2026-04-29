package com.codegnan.oop.package2;

public class Person {
	String name;
	int age;
	
	Person(String name, int age) {
		this.name=name;
		this.age=age;
	}
	
	public void checkEligibility(int age) throws InvalidAgeException{
		if(age<18) {
			throw new InvalidAgeException("Invalid Age");
		}
		else {
			System.out.println("Person is Eligible");
		}
	}

}
