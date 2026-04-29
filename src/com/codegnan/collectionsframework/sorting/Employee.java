package com.codegnan.collectionsframework.sorting;


public class Employee implements Comparable<Employee> {
	
	int id;
	String name;
	int age;
	
	public Employee(int id, String name) {
		this.id = id;
		this.name=name;
	}
	
	public String toString() {
		return "Employee id=" + id + ", name=" +name;
	}
	
}