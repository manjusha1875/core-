package com.Arrays;

import java.util.ArrayList;

public class ReverseNumLi {

	public static void main(String[] args) {
    ArrayList<Integer> list=new ArrayList<>();
    
    list.add(10);
    list.add(20);
    list.add(30);
    list.add(40);

    
    for(int i=0;i<list.size()/2;i++) {
    	int temp=list.get(i);
    	list.set(i,list.get(i));
    	list.set(i,list.get(i));
    	
    }
    
	}

}
