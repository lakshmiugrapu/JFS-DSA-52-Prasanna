package Practise;

public class DeleteArr {

	    public static void main(String[] args) {
	        
	        int[] arr = {12,89,37,81,73};
	        int position = 2; 
	        
	        int[] newArr = new int[arr.length - 1];
	        int j=0;
	        for(int i=0;i<arr.length;i++) {
	        	if(i==position) {
	        		continue;
	        	}
	        	newArr[j]=arr[i];
	        	j++;
	        	System.out.println(newArr[i]+ " ");
	        }
	    }
}


