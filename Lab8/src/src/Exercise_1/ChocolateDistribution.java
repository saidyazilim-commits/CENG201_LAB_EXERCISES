package Exercise_1;

import java.util.Arrays;
import java.util.Scanner;

public class ChocolateDistribution {

    // TODO 1: Implement Merge Sort.
    public static void mergeSort(int[] arr, int left, int right) {

        // Step 1: Check whether the subarray has more than one element.
        if (left < right) {

            // Step 2: Find the middle index.
            int mid = left + (right - left) / 2;

            // Step 3: Recursively sort the left half.
            mergeSort(arr, left, mid);

            // Step 4: Recursively sort the right half.
            mergeSort(arr, mid + 1, right);

            // Step 5: Merge the two sorted halves.
            merge(arr, left, mid, right);
        }
    }

    // TODO 2: Merge two sorted subarrays.
    public static void merge(int[] arr, int left, int mid, int right) {

        // Step 1: Create temporary arrays for the left and right halves.
        int[] leftArr = new int[mid - left + 1];
        int[] rightArr = new int[right - mid];

        // Step 2: Copy the elements into the temporary arrays.
        for (int a = 0; a < leftArr.length; a++) {
            leftArr[a] = arr[left + a];
        }
        for (int b = 0; b < rightArr.length; b++) {
            rightArr[b] = arr[mid + 1 + b];
        }

        // Step 3: Initialize index variables for both arrays
        // and the original array.
        int i = 0;
        int j = 0;
        int k = left;

        // Step 4: Compare elements and copy the smaller one
        // into the original array.
        while (i < leftArr.length && j < rightArr.length) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }

        // Step 5: Copy any remaining elements.
        while (i < leftArr.length) {
            arr[k++] = leftArr[i++];
        }
        while (j < rightArr.length) {
            arr[k++] = rightArr[j++];
        }
    }

    // TODO 3: Find the minimum difference.
    public static int[] findMinDifference(int[] arr, int m) {

        int n = arr.length;

        // Step 1: Check whether the number of students is valid.
        // If m <= 0 or m > n, return null.
        if (m <= 0 || m > n) {
            return null;
        }

        // Step 2: Sort the array using the mergeSort() method.
        mergeSort(arr, 0, n - 1);

        // Step 3: Initialize the minimum difference.
        int minDifference = Integer.MAX_VALUE;

        // Step 4: Starting index of the best group.
        int startIndex = 0;

        // Step 5: Examine every consecutive group of m packets.
        for (int i = 0; i <= n - m; i++) {

            // Step 6: Difference between last and first elements.
            int difference = arr[i + m - 1] - arr[i];

            // Step 7: Keep the smallest difference.
            if (difference < minDifference) {
                minDifference = difference;
                startIndex = i;
            }
        }

        // Step 8: Create a new array of size m.
        int[] selected = new int[m];

        // Step 9: Copy the selected packets.
        for (int i = 0; i < m; i++) {
            selected[i] = arr[startIndex + i];
        }

        // Step 10: Return the selected packets.
        return selected;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter total number of chocolate packets: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of packets!");
            input.close();
            return;
        }

        int[] packets = new int[n];

        System.out.println("Enter the chocolates in each packet:");
        for (int i = 0; i < n; i++) {
            packets[i] = input.nextInt();
        }

        System.out.print("Enter number of students: ");
        int m = input.nextInt();

        int[] selected = findMinDifference(packets, m);

        if (selected == null) {
            System.out.println("Invalid number of students!");
        } else {
            System.out.println("\n--Output--");
            System.out.println("Selected packets: " + Arrays.toString(selected));
            System.out.println("Minimum difference: " + (selected[m - 1] - selected[0]));
        }

        input.close();
    }
}