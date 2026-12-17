package com.Collections;

import java.util.TreeSet;

public class SortedSet {

	public static void main(String[] args) {
		java.util.SortedSet<Integer> s = new TreeSet<>();

		s.add(45);
		s.add(10);
		s.add(1);
		s.add(33);
		s.add(4);
		s.add(7);

		System.out.println(s);
		System.out.println(s.first());
		System.out.println(s.last());

		System.out.println(s.headSet(4));
		System.out.println(s.tailSet(7));
	}

}
