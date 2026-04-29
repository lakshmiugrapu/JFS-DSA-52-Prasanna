package com.codegnan;

public class ArmStrongNumber {

	public static void main(String[] args) {
		int num = 153;
		int original=num;
		int sum=0;
		
		
		while(num>0) {
			int rem=num%10;
			sum=sum+(rem*rem*rem);
			num=num/10;
		}
		
		if(sum==original) {
			System.out.println("ArmStrong number");
		}
		else {
			System.out.println("NOT a Armstrong Number");
		}
	}

}
