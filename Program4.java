//first duplicate element

import java.util.*;
class FirstDuplicateIndex {

	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size:");
		int size = sc.nextInt();

		int arr[] = new int[size];

		for(int i=0; i<arr.length; i++) {
			
			System.out.println("Enter Array Elements: ");
			arr[i] = sc.nextInt();
		}
		
		boolean value = false;
		for(int i=0; i<arr.length; i++) {
			
			for(int j=i+1; j<arr.length; j++) {
				
				if(arr[i] == arr[j]) {
					System.out.println(" Duplicate Element index " + i);
					value = true;
					break;
				} 
				if(value == false) {
					break;
				}

			}
		}

		if(value == false) {
			System.out.println("No Duplicate Element");
		}
	}
}
