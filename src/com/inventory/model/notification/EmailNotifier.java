package com.inventory.model.notification;

public class EmailNotifier implements Notifier {
    public void notifyUser(String msg) {
        System.out.println("[EMAIL] Notification sent: " + msg);
    }
}
