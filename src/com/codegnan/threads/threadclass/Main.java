package com.codegnan.threads.threadclass;

public class Main {
	
	public static void main(String[]args) {
		
		MyThread t1 = new MyThread();
		t1.start();
		
		
		//Thread created by implementing Runnable interface
		RunnableThread runnable = new RunnableThread();
		Thread c1 = new Thread(runnable);
		c1.start();
	}

}
