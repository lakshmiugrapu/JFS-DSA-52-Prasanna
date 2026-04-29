package com.codegnan.collectionsframework.sorting.mapcomparator;

public class Employee {
	
	int id;
	String name;
	int age;
	
	public Employee(int id, String name,int age) {
		this.id=id;
		this.name=name;
		this.age=age;
	}
	

	public String toString() {
		return "Employee id=" + id +", age=" + age+", name=" +name;
	}
	
}