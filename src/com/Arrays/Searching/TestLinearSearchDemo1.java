package com.Arrays.Searching;

import java.util.Scanner;

public class TestLinearSearchDemo1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("main method started");

		int arr[] = { 10, 20, 30, 40, 50 };

		System.out.println("Enter search element:");
		int key = sc.nextInt();

		boolean found = false;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == key) {
				System.out.println("Element found at index: " + i);
				found = true;
				break;
			}
		}

		if (found == false) {
			System.out.println("Element not found");
		}

		sc.close();
	}
}