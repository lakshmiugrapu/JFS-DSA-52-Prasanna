package Practise;

public class Demo1 {
    public static void main(String[]args) {
    	int nums[]= {45,89,12,80};
    	
       	System.out.println(nums[0]);
		System.out.println(nums[1]);
		System.out.println(nums[2]);
		System.out.println(nums[3]);
		//System.out.println(nums[4]);
		
		System.out.println("======by using normal for loop======");
		
		//for loop
		for(int i=0;i<4;i++) {
			System.out.println(nums[i]);//nums[0],nums[1]
		}
		
		int len=nums.length;
		System.out.println("array length:"+len);
		
		System.out.println("=======by using length property in for loop=======");
		//iteration values by using 
		for(int i=0;i<=nums.length;i++) {
			System.out.println(nums[i]);
			
		}
		
		//enhanced for loop
		for(int num: nums) {
			System.out.println(num);
			System.out.println("=======by using enhanced for loop======");
			
		}
    }
    
}
