package Practise;

public class SecondLargest {
	    public static void main(String[] args) {
	        int[] arr = {22,24,23,27,29};

	        int first = Integer.MAX_VALUE;
	        int second = Integer.MAX_VALUE;

	        for (int num : arr) {
	            if (num > first) {
	                second = first;
	                first = num;
	            } else if (num > second && num != first) {
	                second = num;
	            }
	        }

	        if (second == Integer.MAX_VALUE) {
	            System.out.println("No second largest element");
	        } else {
	            System.out.println("Second largest number is: " + second);
	        } 
	        
	    }
	}


