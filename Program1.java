//check whether array is palindrome or not

import java.util.*;
class AscendingOrNotArray {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Size ");
		int size = sc.nextInt();

		int arr[] = new int[size];

		System.out.println("Enter Array Elements ");
		for(int i=0; i<arr.length; i++) {

			arr[i] = sc.nextInt();
		}
		
		boolean value = false;
		for(int i=0; i<arr.length-1; i++) {
			
			if(arr[i]>arr[i+1]) {
				value = true;
				break;
			}
		}

		if(value == true) {
			System.out.println("Not Ascending");

		} else {
			System.out.println("Ascending");
		}


	}
}
