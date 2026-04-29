package com.codegnan.threads.threadclass;

public class Consumer implements Runnable {

	private Message message;
	 
	public Consumer(Message message) {
	    this.message=message;	
	}
	
	public void run() {
		for(int i=0;i<10;i++)
			message.read();
	}
	
}
