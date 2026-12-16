package com.Arrays.twopointers;

import java.util.ArrayList;
import java.util.Collections;

public class SingleList {

	public static void main(String[] args) {
   ArrayList <Integer> list1=new ArrayList<>();
   
   list1.add(1);
   list1.add(3);
   list1.add(5);
   
 ArrayList <Integer> list2=new ArrayList<>();
   
   list1.add(2);
   list1.add(4);
   list1.add(6);
   
   ArrayList <Integer> merged=new ArrayList<>();
  merged.addAll(list1);
  merged.addAll(list2);
  
  System.out.println("Merged and sort All the elements"+merged);
  
  //using predefined 
  Collections.sort(merged);
  System.out.println("merged collection sort"+merged);
  
	}

}
