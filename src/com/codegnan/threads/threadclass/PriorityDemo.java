package com.codegnan.threads.threadclass;

public class PriorityDemo extends Thread{
	
	public PriorityDemo(String name) {
		super(name);
	}
	
	public void run() {
		
		
		for(int i=1; i<=5;i++) {
			
			
			System.out.println("ThreadP: "+Thread.currentThread().getName()+
					           "|Priority: "+Thread.currentThread().getPriority()
					           + "Value: "+i);
		}
	}

}
