package Practise;

public class MimDemo {
	 public static void main(String[] args) {
	        int[] arr = {23, 89, 19, 37, 18}; 
	        int min = arr[0];
	        for (int i = 1;i <arr.length;i++) {
	            if (arr[i]>min) {
	                min = arr[i];  
	            }
	        }

	        System.out.println("Minimum element in the array is: " + min);
	    }
	}



