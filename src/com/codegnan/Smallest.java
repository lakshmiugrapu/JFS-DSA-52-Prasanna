package com.codegnan;

public class Smallest {

	public static void main(String[]args) {
		int arr[] = {12,25,3,4,55};
		
		int min = arr[0];
		int max = arr[0];
	    
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
			if(arr[i]<max) {
				max=arr[i];
			}
		}
		
		System.out.println("Smallest"+min);
		System.out.println("Longest"+max);
		
		
	}
}
