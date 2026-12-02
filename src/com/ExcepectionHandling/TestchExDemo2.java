package com.ExcepectionHandling;

import java.io.FileReader;
import java.io.IOException;

//FileNotFoundException
//Read the content  from the file to console !!
public class TestchExDemo2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("main method started");
//		unhandled exception type
		FileReader fr = new FileReader("c:\\user\\manju\\manju java\\test\\hello123.txt");
		int i = fr.read();// unhandled exception
		while (i != -1) {
			System.out.println((char)i);
			i = fr.read();// unhandled exception type IOException
			Thread.sleep(100);
		}
		System.out.println();
		System.out.println("main method ended!!");
	}
}
