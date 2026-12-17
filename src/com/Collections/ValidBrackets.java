package com.Collections;

import java.util.Scanner;
import java.util.Stack;

public class ValidBrackets {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started");
		Stack<Character> st = new Stack<>();
		boolean found = true;
		String str = "{[()]}";

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch == '{' || ch == '[' || ch == '(') {
				st.push(ch);
			} else {
				if (st.isEmpty()) {
					found = false;
					break;
				}
				char x = st.pop();
				if ((ch == '}' && x != '{') || (ch == '[' && x != ']') || (ch == '(' && x != ')')) {
					found = false;
					break;

				}
			}
		}
		if (!st.isEmpty()) {
			found = false;

		}
		System.out.println(found);
		sc.close();
	}

}
