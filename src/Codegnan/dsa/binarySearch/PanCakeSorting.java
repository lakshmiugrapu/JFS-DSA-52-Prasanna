package Codegnan.dsa.binarySearch;

public class PanCakeSorting {
	   
    public static void flip(int[] arr, int end) {
	        int start = 0;
	        
	        while (start < end) {
	            int temp = arr[start];
	            arr[start] = arr[end];
	            arr[end] = temp;
	            start++;
	            end--;
	        }
	    }

	    static int findMaxIndex(int[] arr, int n) {
	        int maxIndex = 0;
	        for (int i = 1; i < n; i++) {
	            if (arr[i] > arr[maxIndex]) {
	                maxIndex = i;
	            }
	        }
	        return maxIndex;
	    }

	    
	    static void pancakeSort(int[] arr, int n) {
	        for (int currSize = n; currSize > 1; currSize--) {
	           
	            int maxIndex = findMaxIndex(arr, currSize);

	           
	            if (maxIndex != currSize - 1) {
	                
	                flip(arr, maxIndex);
	               
	                flip(arr, currSize - 1);
	            }
	        }
	    }


	    public static void main(String[] args) {
	        int[] arr = {3, 6, 1, 9, 4};
	        int n = arr.length;

	        pancakeSort(arr, n);
	        System.out.println("Sorted array:");
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	    }
	}



