//sum of odd and even no.

import java.util.*;
class SumOfOddAndEven {

		public static void main(String[]args) {	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Size:");
	int size = sc.nextInt();

	int arr[] = new int[size];
	
	for(int i=0; i<arr.length; i++) {
		
		System.out.println("Enter Elements:");
		arr[i] = sc.nextInt();
	}

	int evensum = 0;
	int oddsum = 0;

	for(int i=0; i<arr.length; i++) {

		if(arr[i]%2==0) {
			evensum += arr[i];

		} else {
			oddsum += arr[i];
		}
	}
	
	System.out.println("Odd-Sum : "+ oddsum);

	System.out.println("EvenSum : " + evensum);
}

}
