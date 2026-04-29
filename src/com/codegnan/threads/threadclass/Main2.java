package com.codegnan.threads.threadclass;

public class Main2 {
	
		public static void main(String[] args) {
			PriorityDemo t1=new PriorityDemo("Low Priority Thread");
			PriorityDemo t2=new PriorityDemo("Normal Priority Thread");
			PriorityDemo t3=new PriorityDemo("High Priority Thread");
			
			//setting Priorities;
			t1.setPriority(Thread.MIN_PRIORITY);
			t2.setPriority(Thread.NORM_PRIORITY);
			t3.setPriority(Thread.MAX_PRIORITY);
			
			//start the threads;
			t1.start();
			t2.start();
			t3.start();
		} 
}

		  