package com.jdbcsql.lab;


public class jdbc extends Thread {

    String jdbcName;
    double marks;

    void Thread(String jdbcName, double marks) {
        this.jdbcName =jdbcName ;
        this.marks = marks;
    }

    public void run() {
        System.out.println("jdbcName: " + "manju");
        System.out.println("jdbcName: " + "anju");
        System.out.println("marks: " + 100);
        System.out.println("jdbc extends implemented thread");
    }
}


