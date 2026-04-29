package com.codegnan;

public class Student {
	int id;
	String name;
	String course;
	double fee;
	
	Student(int id, String name, String course, double fee){
		
		this.id=id;
		this.name=name;
		this.course=course;
		this.fee=fee;
			
	}
	
	Student(String name){
		//call a 4 arguments constractor
		this(1,name,"Course Not assigned", 1.0);
	}
		
	Student(){}
		
	 Student(int id, string name, double fee){
		 this(id,name,"not assigned",fee);
		
	 }
	 //copy constructor
	 
	 Student(Student student){
		 this.id=student.id;
		 this.name=student.name;
		 this.course=student.course;
		 this.fee=student.fee;
	 }
	  
	
	void display() {
		System.out.println("ID:" +id);
		System.out.println("Name:" +name);
		System.out.println("Course:" + course);
		System.out.println("Fee:" + fee);
	}
	  
	void applyDiscount(double Discountamount) {
		
		fee= fee-Discountamount;
		
	}
	
	public static void main(String[]args) {
		
		
	    Student student1= new Student(100,"Sita","Java",50000.00);
	    student1.display();
	    
	    
	    //Copy student1 to student2 using Copy constructor
	    Student student2= new Student(student1);
	    student2.applyDiscount(1000);
	    student2.display();
	}

}
