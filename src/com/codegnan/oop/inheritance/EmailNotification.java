package com.codegnan.oop.inheritance;

public class EmailNotification implements Message {
	public void sendMessage(String message) {
		System.out.println("Email sent:" +message);
	}
	public void sendAlert(String message) {
		System.out.println("Email Alert Sent: "+message);
	}

}
