package com.codegnan.collectionsframework.sorting.mapcomparator;


import java.util.Map;
import java.util.TreeMap;

import com.codegnan.collectionsframework.sorting.comparator.Employee;

public class TreeMapSortDemo {
	
	public static void main(String[] args) {
		
		TreeMap<Employee,Character> empMap = new TreeMap<> (new IdComparator());
		
		empMap.put(new Employee(100,"Jikki",32), 'A');
		empMap.put(new Employee(100,"Suman",21), 'B');
		empMap.put(new Employee(100,"Lucky",22), 'C');
		
		
		for(Entry<Employee,Character> entry:empMap.entrySet()) {
			System.out.println(entry.getKey() +" "+entry.getValue());
		}
	}

}
