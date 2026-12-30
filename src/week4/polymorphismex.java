package week4;

import java.util.Arrays;

class mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}


public class polymorphismex {
    public static void main(String[] args) {
        mat obj = new mat();
        System.out.println(obj.add(1, 2));
        System.out.println(obj.add(1, 2, 3));

    }
}

/*
polymorphism-2 types

compiletime polymorphism(method overloading)
runtime polymorphism(method overriding)

compiletime polymorphism
----------------------------------------------------------------
same class
method name should same
method type should same
number of parameters should be different
-----------------------------------------------------------------
runtime polymorphism
-----------------------------------------------------------------
multiple classes
method name should same
method type should same
number of parameters should be same
-----------------------------------------------------------------
 */