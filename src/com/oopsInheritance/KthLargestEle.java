package com.oopsInheritance;

//1.Write a Java Program to find the K’th largest element in given integer array?
//int[] a={4,5,7,1,3}
//int k=3
//output:-4
import java.util.Arrays;
public class KthLargestEle {

	    public static void main(String[] args) {

	        int[] a = {4, 5, 7, 1, 3};
	        int k = 3;

	        Arrays.sort(a);

	        System.out.println("Sorted Array: " + Arrays.toString(a));

	        int result = a[a.length - k];

	        System.out.println(k + "rd Largest Element: " + result);
	    }
	}
	