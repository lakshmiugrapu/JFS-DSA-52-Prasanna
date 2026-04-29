package com.codegnan;



public class Prime {
	
	public static void main(String[]args) {
		int a=11;
		int count=0;
		
		for (int i=1;i<=a;i++) {
			
			if (i%a==0) {
				count ++;
			}
		if(count==2) {
			System.out.println("It is Prime");
		}
		else {
			System.out.println("It is Not Prime");
		}
			
		}
	}

}
