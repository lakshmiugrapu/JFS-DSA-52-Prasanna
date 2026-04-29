package com.codegnan;

public class Person {
	
	int personId;
	String personName;
	int personAge;
	
	/*public static void main(String[] args) {
		Person person = new Person();
		person.personId= 101;
		person.personName= "siri";
		person.personAge= 20;
		
		System.out.println(person.personId);
		System.out.println(person.personName);
		System.out.println(person.personAge);
	
	}*/
	
	
	Person(){}
	
	Person(int personId, String personName, int personAge){
		
		this.personId=personId;
		this.personName= personName;
		this.personAge= personAge;
		
	}
	
	public static void displayPersonDetails(Person person) {
		
		System.out.println(person.personId);
		System.out.println(person.personName);
		System.out.println(person.personAge);
	}
	
public static void main(String[] args) {
	 Person person = new Person(100,"Siri",20);  
	 displayPersonDetails(person);
	 
}
}