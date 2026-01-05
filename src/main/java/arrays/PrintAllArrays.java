package arrays;

import java.util.Scanner;

public class PrintAllArrays {

	public static void main(String[] args) {

		
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter array size: ");
		        int n = sc.nextInt();
		        int[] arr = new int[n];

		        System.out.println("Enter " + n + " elements:");
		        for (int i = 0; i < n; i++) {
		            arr[i] = sc.nextInt();
		        }

		        // Using for loop
		        System.out.println("Using for loop:");
		        for (int i = 0; i < arr.length; i++) {
		            System.out.println(arr[i]);
		        }

		        // Using for-each loop
		        System.out.println("Using for-each loop:");
		        for (int value : arr) {
		            System.out.println(value);
		        }

		        sc.close();
		    }
		

}


