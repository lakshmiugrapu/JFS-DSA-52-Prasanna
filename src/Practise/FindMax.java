package Practise;

public class FindMax {
	public static int findMax(int[] arr) {
		int max = arr[0];//consider max value
		for(int i=1;i<arr.length;i++)
		{
			//condition to check max value
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		return max;
	}
	public static void main(String[]args) {
		int arr[]= {12,89,37,28,19,36,93};
		//calling method to find maximum element
		 System.out.println("Maximum element :"+FindMax.findMax(arr));
	}

}
