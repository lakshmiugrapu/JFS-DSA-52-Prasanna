package Practise;

	import java.util.Arrays;

	public class InsertingSort {
	    public static void insertionSort(int arr[]) {
	        for (int i = 1; i < arr.length; i++) {
	            int key = arr[i];
	            int j = i - 1;

	            // Shift elements greater than key to one position ahead
	            while (j >= 0 && arr[j] > key) {
	                arr[j + 1] = arr[j];
	                j=j-1;
	            }
	            arr[j + 1] = key;
	        }
	    }

	   public static void main(String[] args) {
	        int arr[] = {12, 11, 13, 5, 6};
	        insertionSort(arr);
	        System.out.println("Sorted Array: " + Arrays.toString(arr));
	    }

	}



