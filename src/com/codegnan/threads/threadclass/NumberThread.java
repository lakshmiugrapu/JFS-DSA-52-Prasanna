package com.codegnan.threads.threadclass;

public class NumberThread {
	
	public static void main(String[] args) {
		
		
		RunnableThread Runnable = new RunnableThread();
		Thread t2 = new Thread(Runnable);
		t2.start();
		
		
		
		
		try {
			Thread.sleep(1000);		
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
	}
}