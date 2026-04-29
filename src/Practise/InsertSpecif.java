package Practise;

public class InsertSpecif {
	public static void main(String[]args) {
		//creating an array
		int[] arr= {12,89,37,81,73};
		
		int position=2;
		int element=77;
		//cerate new array with extra space
		int newArr[] = new int[arr.length+1];
		//send before index values into new array
		
		for(int i=0;i<position;i++) {
			newArr[i]=arr[i];
		}
		//inserting element in specific position
		newArr[position]=element;
	    //insert remaning values from old to new
		for(int i=position;i<arr.length;i++) {
			newArr[i+1]=arr[i];
		}
			
			//traverse elements new array
			for(int el:newArr) {
				System.out.println(el+" ");
			}
		
		
	}
	
	

}
