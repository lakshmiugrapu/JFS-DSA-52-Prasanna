package Practise;

import java.util.Arrays;

public class AscendingDecendingDemo {
	    public static void bubbleAscending(int arr[]) {
	        for(int i = 0; i < arr.length - 1; i++) {
	            for(int j = 0; j < arr.length - i - 1; j++) {
	                if(arr[j] > arr[j+1]) {
	                    int temp = arr[j];
	                    arr[j] = arr[j+1];
	                    arr[j+1] = temp;
	                }
	            }
	        }
	    }

	    public static void bubbleDescending(int arr[]) {
	        for(int i = 0; i < arr.length - 1; i++) {
	            for(int j = 0; j < arr.length - i - 1; j++) {
	                if(arr[j] < arr[j+1]) {   // flipped condition
	                    int temp = arr[j];
	                    arr[j] = arr[j+1];
	                    arr[j+1] = temp;
	                }
	            }
	        }
	    }

	    public static void main(String[] args) {
	        int arr[] = {5, 6, 9, 4, 8, 2};

	        // Ascending
	        int[] ascArr = arr.clone();
	        bubbleAscending(ascArr);
	        System.out.println("Ascending: " + Arrays.toString(ascArr));

	        // Descending
	        int[] descArr = arr.clone();
	        bubbleDescending(descArr);
	        System.out.println("Descending: " + Arrays.toString(descArr));
	    }
	}
