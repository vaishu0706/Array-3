//count of digits

import java.util.*;
class CountOfElments {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size:");
		int size = sc.nextInt();

		int arr[] = new int[size];

		for(int i=0; i<arr.length; i++) {
			
			System.out.println("Enter Array Elements:");
			arr[i] = sc.nextInt();
		}

		for(int i=0; i<arr.length; i++) {
			
			int count = 0;
			while(arr[i] != 0) {
				int rem = arr[i]%10;
				count++;
				arr[i]/=10;
			}
			System.out.print(count + "	");
		}
	}
}
