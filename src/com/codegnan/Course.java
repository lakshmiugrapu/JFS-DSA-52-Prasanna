package com.codegnan;

public class Course {
	String courseName; // default null
	double courseFee;  // default 0.0
	int courseDuration; //0
	
	
	// Course(){}
	Course(){
		System.out.println("Course Object created");
	}
	
	Course (String c, double f, int d){
		
		courseName=c;
		courseFee=f;
		courseDuration=d;
	}
	
	public static void main(String[] args) {
		Course course = new Course("java",50000.00,100);
		System.out.println(course.courseName);
		System.out.println(course.courseFee);
	    System.out.println(course.courseDuration);
	    
		
		//System.out.println(course);
		course.courseName="Java";
		course.courseFee=50000.00;
		course.courseDuration=100;
		
		System.out.println(course.courseName);
		

	}

}
