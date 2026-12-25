package com.jdbcsql.lab;

public class TrafficSignal extends Thread {

	public void run() {

		try {
			String s = "RED,YELLOW,GREEN";

			String words[] = s.split(",");

			for (int i = 0; i < words.length; i++) {

				System.out.println(words[i] + " Signal");

				if (words[i].equals("RED")) {
					Thread.sleep(5000);
				} else if (words[i].equals("YELLOW")) {
					Thread.sleep(2000);
				} else {
					Thread.sleep(5000);
				}
			}

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {

		TrafficSignal t = new TrafficSignal();
		t.start();

	}
}
