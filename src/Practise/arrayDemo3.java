package Practise;


import java.util.Arrays;

public class arrayDemo3 {
	public static void main(String[]args) {
		
		int [] srt= {56,92,63,92};
		//sort the array
		Arrays.sort(srt); //sorting array
		
		System.out.println(Arrays.toString(srt));  //readable format
		
		
		//search an element in array
		
		int srch[]= {34,89,17,29};
		int index=Arrays.binarySearch(srch, 5);
		System.out.println("index location is :"+index);
		
		//check both array equal or not
		int arr1[]= {1,2,3,4};
		int arr2[]= {1,2,3,4};
		boolean isEqual=Arrays.equals(arr1, arr2);
		System.out.println("equal or not :"+isEqual);
		
		//copy of values into task 1 task 2
		int cpy[]= {1,2,4,6,7,8};
		
		int[] newarr=Arrays.copyOf(cpy,10);
		System.out.println(Arrays.toString(newarr));
		
		//copyofRange(arr,f1,li) based on index to index
		
		int cpr[]= {34,90,19,37,4,18,3,7,49,19,27};
		int[] nwarr=Arrays.copyOfRange(cpr, 3, 17);
		System.out.println("new array is :" +Arrays.toString(nwarr));
		
		//fill specified values inside array fill()
		
		int fnew[]= new int[5];
		Arrays.fill(fnew, 8);
		System.out.println();
		}
	}


  