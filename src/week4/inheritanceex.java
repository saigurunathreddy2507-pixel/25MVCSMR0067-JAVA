package week4;

import java.util.Arrays;

class father{
    int height(){
        return 6;

    }
}
class tharak extends father{
    int height(){
        return 7;
    }

}

public class inheritanceex {
    public static void main(String[] args) {
        tharak obj=new tharak();

        System.out.println(obj.height());

    }

}

/*
Inheritance
acuring properties and methods from one class to another class
single
multilevel
hieraricialv

 */