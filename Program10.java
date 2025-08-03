//Factorial of Array

import java.util.*;
class FactorialOfArray {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size: ");
		int size = sc.nextInt();

		int arr[] = new int[size];

		for(int i=0; i<arr.length; i++) {
			
			System.out.println("Enter Elements: ");
			arr[i] = sc.nextInt();
		}

		for(int i=0; i<arr.length; i++) {
			
			int fact = 1;
			for(int j=1; j<=arr[i]; j++) {
				
				fact *= j;
			}
			
			System.out.print(fact + "	");
		}
	}
}

