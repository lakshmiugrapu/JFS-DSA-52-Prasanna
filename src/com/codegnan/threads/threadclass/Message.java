package com.codegnan.threads.threadclass;

public class Message {
	
private boolean isMessageAvailable = false;
	
	
	public synchronized void write() {
		try {
			while(isMessageAvailable) {
				wait();
			}
			
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Writing Message");
		isMessageAvailable=true;
		notify();
	}
	
	public synchronized void read() {
		try {
		while(!isMessageAvailable) {
			wait();
		}
		}
		catch(InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("Read the message");
		isMessageAvailable=false;
		notifyAll();
	
	}

}