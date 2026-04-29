package com.codegnan.oop.inheritance;

public class SMSNotification implements Message {
	
	public void sendMessage(String message)  {
		System.out.println("SMS sent: "+message);
		
	}
	
	public void sendAlert(String message)  {
		System.out.println("SMS Alert Sent: "+message);
	}

}
