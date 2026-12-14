package org.example.factory;

public class SMSFactory implements NotificationFactory{

    @Override
    public Notification createNotification() {
        return new SmsNotification();
    }

    @Override
    public Template createTemplate() {
        return new SMSTemplate();
    }
}
