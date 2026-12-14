package org.example.singleton;

public class Main {
    static void main() {

        //Two  new objects and sum will be 11, 8
        /*Calculator c1 = new Calculator();
        Calculator c2 = new Calculator();*/

        // Single instance object and return same value as 8
        /*Calculator c1 = Calculator.getInstance();
        Calculator c2 = Calculator.getInstance();*/

        //It will create two objects , result will be 11, 8 , because the getinstance method from calculator returns different object for each call
       /* Calculator c1 = Calculator.getInstance();
        Calculator c2 = Calculator.getInstance();*/

        //In this case it will return single object adn result will be the latest values
   /*     Calculator c1 = Calculator.getInstance();
        Calculator c2 = Calculator.getInstance();

        c1.a = 10;
        c1.b = 1;

        c2.a= 3;
        c2.b=5;

        System.out.println(c1.sum());
        System.out.println(c2.sum());*/

       Thread t1 = new Thread( () ->{
           Calculator.getInstance();
       });

       Thread t2 = new Thread( () ->{
           Calculator.getInstance();
       });

       t1.start();
       t2.start();
    }
}
