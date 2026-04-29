package Codegnan.dsa.binarySearch;

import java.util.Arrays;
public class QuickSort {

	    // QuickSort function
	    public static void quickSort(int arr[], int low, int high) {
	        if (low < high) {
	            int pi = partition(arr, low, high);
	            quickSort(arr, low, pi - 1);
	            quickSort(arr, pi + 1, high);
	        }
	    }

	    // Partition function
	    private static int partition(int arr[], int low, int high) {
	        int pivot = arr[high]; // choosing last element as pivot
	        int i = (low - 1);     // index of smaller element

	        for (int j = low; j < high; j++) {
	            // If current element is smaller than or equal to pivot
	            if (arr[j] <= pivot) {
	                i++;
	                // swap arr[i] and arr[j]
	                int temp = arr[i];
	                arr[i] = arr[j];
	                arr[j] = temp;
	            }
	        }

	        // swap arr[i+1] and pivot
	        int temp = arr[i + 1];
	        arr[i + 1] = arr[high];
	        arr[high] = temp;
	        return i + 1; 
	    }

	    // Driver code
	    public static void main(String[] args) {
	        int arr[] = {7, 3, 8, 1, 2, 6, 9, 5};
	        System.out.println("Original Array:");
	        System.out.println(Arrays.toString(arr));

	        quickSort(arr, 0, arr.length - 1);

	        System.out.println("Sorted Array:");
	        System.out.println(Arrays.toString(arr));
	    }
	}



