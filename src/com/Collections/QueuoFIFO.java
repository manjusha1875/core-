
package com.Collections;

import java.util.LinkedList;
import java.util.Queue;

public class QueuoFIFO {

	public static void main(String[] args) {

		Queue<Integer> q = new LinkedList<>();

		// Insertion
		q.add(10);
		q.add(50);
		q.add(30);
		q.add(40);

		System.out.println("Queue Elements: " + q);

		// First element
		System.out.println("Peek Element: " + q.peek());

		// Deletion
		System.out.println("Removed Element: " + q.poll());

		// After deletion
		System.out.println("Queue Elements: " + q);
	}
}
