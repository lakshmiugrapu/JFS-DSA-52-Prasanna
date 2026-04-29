package Practise;

public class CountMin {
	public static void main(String[] args) {
        int[] arr = {23, 89, 19, 37, 18}; 
        int min = arr[0];
        for (int i = 1;i <arr.length;i++) {
            if (arr[i]>min) {
                min = arr[i];  
            }
        }
        int count = 0;
        for (int i = 0;i<arr.length;i++) {
        	if(arr[i] == min) {
        		count++;
        	}
        }

        System.out.println("Minimum element in the array is: " + min);
        System.out.println("Count value: " +count);
    }
}



