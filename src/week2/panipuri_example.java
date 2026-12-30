package week2;
class chat{
    int puri;
    int katlet;
    void katletmaking(){
        System.out.println(katlet);
    }
    void purimaking(){
        System.out.println(puri);
    }
}


public class panipuri_example {
    public static void main(String[] args) {
        chat obj=new chat();
        obj.puri=100;
        obj.katlet=20;
        obj.katletmaking();
        obj.purimaking();


    }
}