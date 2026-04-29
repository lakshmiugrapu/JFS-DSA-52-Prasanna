package com.codegnan;

	import java.util.HashMap;
	import java.util.Map;

	public class CourseFeeMap {
	    public static void main(String[] args) {
	       
	        HashMap<String, Integer> courseFees = new HashMap<>();

	        
	        courseFees.put("Java", 50000);//Entry
	        courseFees.put("Python", 2000);//Entry

	        for (Map.Entry<String, Integer> entry : courseFees.entrySet()) {
	            System.out.println("Course: " + entry.getKey() + ", Fee: " + entry.getValue());
	        }
	    }
	}



