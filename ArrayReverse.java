import java.util.Scanner;

// Question 1: Reverse an Array

// Problem Statement
// Given an array of N integers, reverse the array in-place.

// Input Format:

// First line: Integer N (size of array)
// Second line: N space-separated integers
// Output Format:

// Reversed array elements space-separated
// Constraints:

// 1 ≤ N ≤ 10^5
// -10^9 ≤ arr[i] ≤ 10^9
// Example:

// text
// Input:
// 5
// 1 2 3 4 5

// Output:
// 5 4 3 2 1
class ArrayReverse {

    static void arrReverse(int[] arr, int n) {

        int left = 0;
        int right = n - 1;

        while (left < right) {

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    static void printArray(int[] arr, int n) {
        for (int i = 0; i < n; i++) {

            System.out.println("\n" + arr[i] + " ");
        }

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("now enter elements:\n");
        for (int i = 0; i < n; i++) {

            arr[i] = sc.nextInt();
        }

        arrReverse(arr, n);

        printArray(arr, n);

        sc.close();
    }

}