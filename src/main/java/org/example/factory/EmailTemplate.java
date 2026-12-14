package org.example.factory;

public class EmailTemplate implements Template{
    @Override
    public void format() {
        System.out.println("Email template");
    }
}
