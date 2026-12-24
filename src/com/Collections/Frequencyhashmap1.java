
package com.Collections;

import java.util.HashMap;

public class Frequencyhashmap1 {

	static String str = "java is easy";

	public static void main(String[] args) {

		String words[] = str.split(" ");

		HashMap<String, Integer> map = new HashMap<>();

		for (String word : words) {

			if (map.containsKey(word)) {

				map.put(word, map.get(word) + 1);

			} else {

				map.put(word, 1);

			}
		}

		System.out.println(map);
	}
}