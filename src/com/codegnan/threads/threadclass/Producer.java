package com.codegnan.threads.threadclass;

public class Producer implements Runnable {
	
	private Message message;
		public Producer(Message message) {
			this.message= message;
		}
		
		public void run() {
			for(int i=0; i<10; i++) {
				message.write();
				Thread.sleep(500);
			}catch
		
	}

}
