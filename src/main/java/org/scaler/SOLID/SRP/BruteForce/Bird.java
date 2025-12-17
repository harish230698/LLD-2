package org.scaler.SOLID.SRP.BruteForce;

public class Bird {

    String name;
    int height;

    int weight;

    /*
    * This code voilates the SRP principle as each fly() behaviour has been handled in if else condition
    * If new bird needs to be added which extends Bird class we need to add the condition for new birds as well
    * */


    void fly(){
        if(name.equals("Parrot")){

        }else if(name.equals("Pegion")){

        }else{

        }
    }
}
