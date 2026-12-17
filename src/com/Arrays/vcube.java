package com.Arrays;

import java.util.ArrayList;

public class vcube {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>();
		list.add("java");
		list.add("sql");
		list.add("html");
		list.add(1, "spring");
		list.remove(2);
		System.out.println(list);

	}

}
