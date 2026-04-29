package Practise;

public class UpdateArr {
	public static void main(String[] args) {
        
        int[] arr = {12,89,37,81,73};
        int position = 3; 
        int element = 55;
        int[] newArr = new int[arr.length + 1];
   /* for (int i = 0; i < position; i++) {
        newArr[i] = arr[i];
    }

    for (int i = position; i < newArr.length; i++) {
        newArr[i] = arr[i+1];
    }*/

        arr[position] = element; 

        // traverse elements of updated array
        for (int el : arr) {
            System.out.println(el + " ");
        }
   
}
}

