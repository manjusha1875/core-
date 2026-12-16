package com.Arrays;

import java.util.ArrayList;

//missing numbers
public class ArrRange {

	public static void main(String[] args) {
	   ArrayList<Integer>list=new ArrayList<>();
	   list.add(2);
	   list.add(4);
	   list.add(6);
	   list.add(8);
	   for(int i=0;i<list.size();i++) {
		   list.set(i, list.get(i)+1);
	   }

System.out.println(list);
	}

}
