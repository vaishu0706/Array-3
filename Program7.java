// Print Composite Numbers

import java.util.*;
class CompositeNumbers {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size");
		int size = sc.nextInt();

		int arr[] = new int[size];

		for(int i=0; i<arr.length; i++) {
			
			System.out.println("Enter Array Elements: ");
			arr[i] = sc.nextInt();
		}

		
		for(int i=0; i<arr.length; i++) {
		
			int count = 0;
			for(int j=1; j<=arr[i]; j++) {
				
				if(arr[i] % j == 0) {
					count++;
				}
			}

		if(count != 2) {
			System.out.print(arr[i] + "	");
		}	

		}
	}
}
