package com.inventory.model.notification;

public class SMSNotifier implements Notifier {
    public void notifyUser(String msg) {
        System.out.println("[SMS] Notification sent: " + msg);
    }
}
