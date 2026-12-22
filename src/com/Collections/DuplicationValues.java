package com.Collections;

import java.util.HashMap;
import java.util.HashSet;

public class DuplicationValues {

	public static void main(String[] args) {
   HashMap<Integer,String>map=new HashMap<>();
   map.put(1, "java");
   map.put(2, "python");
   map.put(3, "java");
   map.put(4, "sql");
   map.put(5, "python");
   
   HashSet<String>set =new HashSet<>();
   for(String value:map.values()) {
	   if(!set.add(value)) {
		   System.out.println(value);
	   }
	   
   }

	}

}
