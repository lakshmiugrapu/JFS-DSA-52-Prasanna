package com.codegnan.threads.threadclass;

public class MyThread extends Thread {
	public void run() {
		System.out.println("Thread is running"+ MyThread.currentThread());
	}

}
