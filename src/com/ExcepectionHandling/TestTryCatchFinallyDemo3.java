package com.ExcepectionHandling;
//try catch finally combination&checked exceptions
//-Any exception are checked by the compiler at compile-time before coming in runtime
//-IoException
//-fileNotFoundException
//-InterruptedException
//-SqlException
//-classNotFoundException
public class TestTryCatchFinallyDemo3 {

	public static void main(String[] args) {
		System.out.println("main method starteed");
		try {
			System.out.println("in try-1");
			System.out.println(10 / 2);
			try {
				System.out.println("in try 2");
				System.out.println(10 / 0);
			} catch (Exception e) {
				System.err.println("in catch-2");
				try {
					System.err.println("in try-3");
					System.out.println(10 / 0);
				} catch (Exception e1) {
					System.out.println("in catch-3");
				} finally {
					System.out.println("in finally-3");
				}
				try {
					System.out.println("in try-4");
					System.out.println(10 / 0);
				} catch (Exception e2) {
					System.out.println("in catch-4");

				}
				} finally {
				System.out.println("in finally-2");
			}

		} catch (Exception e) {
			System.out.println("in catch-1");
		} finally {
			System.out.println("in finally-1");
		}
		System.out.println("main method ended");
	}

}
