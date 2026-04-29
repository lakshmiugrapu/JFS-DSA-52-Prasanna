package com.codegnan;

import java.util.Scanner;
import java.util.*;
public class GymDemo {
	
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		if (n==1) {
			System.out.println("3000");
		}else if (n==3) {
			System.out.println("6000");
		}else if (n==6) {
			System.out.println("9000");
		}else if (n==9) {
			System.out.println("12000");
		}else if (n==12) {
			System.out.println("15000");
		}else if (n==0) {
			System.out.println("0");
		}else {
			System.out.println("Error");
		}
		
	}

}
