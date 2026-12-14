package org.example.builder;

public class Main {

    static void main() {
        EmailService emailService = new EmailService();
        emailService.sendEmail("mohan", 45, "msr@gmail.com");
        LoginService login = new LoginService();
        login.registerUser("mohan",47, "msr@gmail.com","vizag");
    }
}
