
package com.jdbcsql.lab;

public class Main {

    public static void main(String[] args) {
System.out.println("main method started");
        jdbc j1 = new jdbc();
        jdbc j2 = new jdbc();
        jdbc j3 = new jdbc();

        j1.start();
        j2.start();
        j3.start();
    }
}
