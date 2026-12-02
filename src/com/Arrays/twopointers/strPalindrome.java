package com.Arrays.twopointers;

import java.util.Scanner;

public class strPalindrome {
	static boolean ispalin(String str) {
		boolean status = true;

		int left=0;
		int right=str.length()-1;
		
		while(left<right) {
			if(str.charAt(left)!=str.charAt(right)) {
				status =false;
				break;
			}
			left++;
			right--;
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String");
		String str = sc.next();
		boolean status = ispalin(str);

		if (status) {
			System.out.println("The Given String Palindrome!!");
		} else {
			System.out.println("The Given String is not Palindrome!!");
		}

	}

}
