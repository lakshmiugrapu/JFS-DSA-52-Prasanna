package com.codegnan.oop.inheritance;

public class NotificationApp {
     public static void main(String[] args) {
		EmailNotification notify = new EmailNotification();
		notify.sendMessage("email notify");
		notify.sendAlert("email alert");
		
		SMSNotification notify1 = new SMSNotification();
		notify1.sendMessage("SMS notify");
		notify.sendAlert("SMS alert");

	}

}
