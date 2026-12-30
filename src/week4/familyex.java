package week4;

import java.util.Arrays;

class ammamma{
    void chubby(){
        System.out.println("cute");
    }


}
class amma extends ammamma{

}
class son extends  amma{
    void engineer(){
        System.out.println("i am engineer");
    }
}
public class familyex {
    public static void main(String[] args) {
        son obj1=new son();
        obj1.chubby();
        //    ammamma obj2=new ammamma();



    }
}