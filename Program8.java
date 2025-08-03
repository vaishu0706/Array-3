//second minimum

import java.util.*;
class SecondMinimum {
	
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size: ");
		int size = sc.nextInt();

		int arr[] = new int[size];

		for(int i=0; i<arr.length; i++) {
		
			System.out.println("Enter Elements:" );
			arr[i] = sc.nextInt();
		}

		int minele = Integer.MAX_VALUE;
	        int secondele = Integer.MAX_VALUE;

		for(int i=0; i<arr.length; i++) {
		
			if(arr[i]<minele) {
				minele = arr[i];
			}
		}
		
		for(int i=0; i<arr.length; i++) {
			
			if(arr[i] != minele && arr[i] < secondele) {
				secondele = arr[i];
			}	
					
		}
		
		System.out.println(secondele);
	}
}
