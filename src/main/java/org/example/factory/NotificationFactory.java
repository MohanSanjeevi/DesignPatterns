package org.example.factory;

import java.util.ArrayList;
import java.util.List;

public interface NotificationFactory {

   Notification createNotification();

   Template createTemplate();

}
