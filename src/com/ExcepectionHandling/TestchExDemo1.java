package com.ExcepectionHandling;

import java.io.File;
import java.io.IOException;
//For every checked exception, there are two scenarios
//ex:-IOException
//Scenarios 1:when compiler checks
//scenario 2:when you will get runtime exception
public class TestchExDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started");
		File f=new File("c:\\user\\sr");
				
				try {
					f.createNewFile();//unhandled exception type IOException
				}catch(IOException e) {
					System.out.println(e.getMessage());
					e.printStackTrace();
//				}
				}
////		throws is the keyword to satisfy the complier when  we have checked exception
//		//what is the Difference between try catch vs throws
//		//whenever you  are looking for graceful termination  then got for try catch blocks
//		//if you are looking for just satisfy the compiler then go for throws
				
//				can we throws for
//				f.createNewFile();
				System.out.println("main method ended");
				System.out.println("main method ended");

	}

}
