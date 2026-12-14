package org.example.factory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
      Notification n1 = new SmsNotification();
      Template t1 = new SMSTemplate();
      n1.send();
      t1.format();
    }
}
