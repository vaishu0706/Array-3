//check whether array is palindrome or not

import java.util.*;
class PalindromeArray {
	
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
		for(int i=0; i<arr.length/2; i++) {
			
			if(arr[i] != arr[size-i-1]) {
				value = true;
				break;
			}
		}

		if(value == false) {
			System.out.println("palindrome");

		} else {
			System.out.println("not palindrome");
		}


	}
}
