package Codegnan.dsa.binarySearch;

import java.util.Arrays;

public class Cake {
	 public static void flip(int[] arr, int end) {
	        int start = 0;
	        
	        while (start < end) {
	            int temp = arr[start];
	            arr[start] = arr[end];
	            arr[end] = temp;
	            start++;
	            end--;
	        }
	        System.out.println("after reverse :"+Arrays.toString(arr));
	    }
	 public static int findMax(int arr[],int n) {
		 int maxInd=0;
		 for(int i=1;i<n;i++)
		 {
			 if(arr[i]>arr[maxInd])
			 {
				 maxInd=i;
			 }
		 }
		 return maxInd;
		 
	 }
	 public static void pansortLogic(int arr[]) {
		 int n=arr.length;
		 for(int curentSize=n;curentSize>1;curentSize--)
		 {
			 int maxIndex=findMax(arr, curentSize);
			 
			 System.out.println("current size :" +curentSize);
			 System.out.println("\n maximum ele index :"+maxIndex);
			 if(maxIndex!=0)
			 {
				 flip(arr, maxIndex);
			 }
			 flip(arr, curentSize-1);
		 }
	 }
	 public static void main(String[] args) {
		 
		 int arr[]= {3,8,2,9,4,6,1,5};
		 System.out.println("before sort :" +Arrays.toString(arr));
		 pansortLogic(arr);
		 System.out.println("after sort :" +Arrays.toString(arr));
	 }

}
