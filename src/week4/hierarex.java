package week4;

import java.util.Arrays;

class mom{
    String colour(){
        return "white";
    }
    int money(){
        int m=10000;
        return m;
    }

}
class  son1 extends mom{
    String colour(){
        return "black";
    };
    int money(){
        return 5000;
    }

}
class son2 extends  mom{
    int money(){
        return 5000;
    }

}


public class hierarex {
    public static void main(String[] args) {
        son1 obj1=new son1();
        son2 obj2=new son2();
        System.out.println(obj2.money());
    }
}