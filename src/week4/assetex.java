package week4;

import java.util.Arrays;

class raju{
    int asset(){
        return 200000;
    }
}
class rajuson extends raju{
    int asset(){
        return 600000;
    }
}

public class assetex {
    public static void main(String[] args) {
//        raju obj=new raju();
//        System.out.println(obj.asset());
        rajuson obj1=new rajuson();
        System.out.println(obj1.asset());
    }
}
