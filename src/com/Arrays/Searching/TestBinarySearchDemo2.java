package com.Arrays.Searching;

import java.util.Scanner;

//Binary search finds an element by dividing the sorted array into half repeatedly
public class TestBinarySearchDemo2 {
	static int binarySearch(int[] arr, int key) {
		int low = 0;
		int high = arr.length - 1;

		while (low < high) {
			int mid = low + (high - low) / 2;// 3

			if (arr[mid] == key) {
				return mid;
			} else if (key < arr[mid]) {
				high = mid - 1;
			} else {
				low = mid + 1;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[] arr = { 10, 20, 30, 40, 50, 60, 70 };

		System.out.println("Enter a no:");
		int key = sc.nextInt();

		int index = binarySearch(arr, key);
		System.out.println("Array of number index:" + index);

	}
 
}
