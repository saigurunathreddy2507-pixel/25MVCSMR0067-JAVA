package week3;

import java.util.Arrays;

public class stringex {
    public static void main(String[] args) {
        String s="tharak";
        String a="gande";
        String b="tharak";
        String c=new String("tharak");
        String d=new String("tharak");
        System.out.println(s==a);
        System.out.println(s==b);
        System.out.println(s==c);
        System.out.println(c==d);

    }
}
/*
string is immutable,it creates new object
2 ways to create object

1) string literal
2)new keyword

== check address reference
.equals() to check the value
 */