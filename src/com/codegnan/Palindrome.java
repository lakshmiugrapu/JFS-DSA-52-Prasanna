package com.codegnan;

public class Palindrome {
   public static void main(String[]args) {
	   int num =292;
	   int rev =0;
	   int rem =0;
	   int temp = num;
	   
	   while(num!=0) {
		   // Tkae the last digit
		  rem = num%10;
		  // to store the last digit in rev
		  rev = rev*10+rem;
		  // remove the last digit
		  num = num/10;
	   }
	   
	   if(temp==rev) {
		   System.out.println("it is a palindrome");
		   
	   }
	   else {
		   System.out.println("it is not palindrome");
	   }
   }
}
 