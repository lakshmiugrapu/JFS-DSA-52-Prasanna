package Practise;

public class Demo5 {
	
	public static int search(int arr[],int target) {
		
		int low=0;  //initial index value
		int high=arr.length-1;  //final index value
		
		while(low<=high) 
		{
			int mid=(low+high)/2;
			if(arr[mid]==target) {
				return mid;
			}
			else if(arr[mid]<target) {
				low=mid+1;
			}
			else {
				high=mid-1;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		int arr[]= {12,13,14,15,16,17,18,19}; //sorted array
		int target=17;
		System.out.println(search(arr, target));
		
	}

}
