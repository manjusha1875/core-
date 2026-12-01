package com.ExcepectionHandling;

public class CheckedExceptionDemo1 {

	public static void main(String[] args) {
		int a = 10;
		int b = 0;

		// 1. ArithmeticException
		try {
			int a1 = 10 / 0;
		} catch (ArithmeticException e) {
			System.out.println("Arithmetic Exception Handled");
		}

		// 2. ArrayIndexOutOfBoundsException
		try {
//			int arr[] = { 10, 20, 30 };
//			System.out.println(arr[5]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array Index Exception Handled");
		}
		
		// 3. NullPointerException
		try {
			String S = null;
			System.out.println(S.length());
		} catch (NullPointerException e) {
			System.out.println("Null Pointer Exception Handled");
		} 
		
		
		 // 4. NumberFormatException
        try {
            int num = Integer.parseInt("ABC");
        } catch (NumberFormatException e) {
            System.out.println("Number Format Exception Handled");
        }finally {
			
			System.out.println("complete the program");

		}

	}

}
