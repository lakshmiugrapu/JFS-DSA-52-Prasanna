package com.codegnan;

public class Shape2 {
	
      public void area(int side1) {
    	  int result = side1 * side1;
    	  System.out.println("Area of Square: "+result);
      }
      
      public void area(int length , int breath) { 
    	  int res = length * breath;  
    	  System.out.println("Area of Rectangle: "+res);
    	  
      }
      
      public void area(double radius) {
    	  double result = Math.PI * radius * radius;
    	  System.out.println("Area of Circle: "+result); 
    	   
      }
      
      
      public static void main(String []args) {
    	  Shape shape = new Shape();
    		  shape.area(2);
    	       shape.area(5,2);
    	       shape.area(3,3);
      }  
}
