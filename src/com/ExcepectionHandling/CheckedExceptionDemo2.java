package com.ExcepectionHandling;

public class CheckedExceptionDemo2 {

	public static void main(String[] args) {
     int a=100;
     int b=0;
     
     try {
    	 System.out.println("in try");
    	 System.out.println("Arithematic Exception ");
     }catch(Exception e){
    	 System.out.println("in catch");
    	 System.out.println("Array Index Exception");
    	 
     }
//     try{
//    	 System.out.println("case class exception");
//     }catch(ClassNotFoundException) {
//    	 System.out.println();
//     }
    	 finally{
     
    	 System.out.println("in finally");
     }
	}

}
