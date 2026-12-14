package org.example.builder;

public class EmailService {

    void sendEmail(String name, int age,String email) {
        User user = new User.UserBuilder()
                .setName(name)
                .setAge(age)
                .setEmail(email)
                .build();
        System.out.println(" Email to user: "+user);

    }
}
