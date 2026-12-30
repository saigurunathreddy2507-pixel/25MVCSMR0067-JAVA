package week6;

abstract class Rehan {
    abstract void engine();
}

class venkat extends Rehan {

    @Override
    void engine() {
        System.out.println("i know how engine works");
    }
}

public class Abstractionex {
    public static  void main(String[] args){


        Rehan obj = new venkat();
        obj.engine();
    }
}

/*
Abstraction - 2types

abstract class
interface

hiding implementation, showing only essential parts

Note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements
 */
/*
hiding implementation, showing only essential parts

Note:
if there is 1 abstract class or 1 interface
there should be atleast 1 class which implements it

abstract class

can have interface variables
contain constructor
supports only single inheritance
uses extends keyword
can have abstract or concrete methods
cannot create object

interface

only public static float variables
no constructor
supports mutiple interface
uses implement

 */


