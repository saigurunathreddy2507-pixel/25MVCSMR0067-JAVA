package week2;

import java.util.Arrays;

class baby{
    String name;
    baby(String name){
        this.name=name;
    }
}

public class constructor {
    public static void main(String[] args) {
        baby obj=new baby("gurunath");
        System.out.println(obj.name);

    }
}
/*
constructor

two types

It is the special type of method(but not a method)
no return type
name should be same as class name
it is used to initialize an object
it is called when an object is created
 */
