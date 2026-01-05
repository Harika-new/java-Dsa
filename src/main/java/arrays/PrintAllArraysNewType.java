package arrays;

public class PrintAllArraysNewType {

    public static void main(String[] args) {

        int[] arr = new int[] {10, 20, 30, 40, 50};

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
    }
}
