package org.example.singleton;

//Basic implementation for singleton
public class Calculator {

    int a;
    int b;

    // this will create single object, but the object will be created even if we use or not.
   // public static Calculator calObj = new Calculator() ;

    public static Calculator calObj;

    //This avoids creating  class object
    private Calculator(){
        System.out.println(" This is calculator instance ");
    }

    public int sum(){
        return a + b;
    }

    public  static Calculator getInstance(){
        // This returns eagrly create object
//        return calObj;

        // This will create new object only when getInstance method called ,and also its not single instance .we can create multiple objects

        //return new Calculator();

        //Lazy initialization, it creates object when getinstance called and only if calObj is null. single instance
        /*if (calObj == null) {
           calObj = new Calculator();
        }*/

        // this will restrict multi thread issue, when multiple thread call it will check if object is null it will
        // synchronized the block and create the object,
        if (calObj == null) {
            synchronized(Calculator.class) {
                if (calObj == null) {
                    calObj = new Calculator();
                }
            }
        }



        return calObj;
    }

}
