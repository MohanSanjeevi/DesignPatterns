package org.example.factory;

public class SMSTemplate implements Template {
    @Override
    public void format() {
        System.out.println("SMS template");
    }
}
