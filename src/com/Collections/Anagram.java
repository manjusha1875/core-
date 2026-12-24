package com.Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Anagram {

	public static void main(String[] args) {
		String[] arr= {"eat","tea","tae","ate","nat","bat"};
		HashMap<String,ArrayList<String>>map=new HashMap<>();
		for(String s:arr) {
			char[] ch=s.toCharArray();
			Arrays.sort(ch);
			String key=new String(ch);
			if(!map.containsKey(key)) {
				map.put(key,new ArrayList<>());
				}
			map.get(key).add(s);
			}
		System.out.println(map.values());
			}

}
