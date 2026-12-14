package org.example.factory;

public class DeliveryService {

    public void sendNotification(){
        NotificationFactory factory = new EmailFactory();
        Notification email = factory.createNotification();
        Template template = factory.createTemplate();
        email.send();
        template.format();
    }
}
