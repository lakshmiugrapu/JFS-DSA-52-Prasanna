package com.codegnan;

public class PrimeNumber {
	
	public static void main(String[]args) {
		int num = 15;
		
		
		for(int i = 2;i<num;i++) {
			if (num % i==0 ){
				break;
			}
			
			if(num>1) {
				System.out.println(num + "it is Prime");
			} else {
				System.out.println(num + "it not a Prime");
			}
		}
	}
        
}
        