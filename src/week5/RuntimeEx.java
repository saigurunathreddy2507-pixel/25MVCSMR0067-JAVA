package Week5;

class tharakfather {
    void ladhu() {
        System.out.println("myfather won");
    }

}

class tharak extends tharakfather {
    void ladhu() {
        System.out.println("me won");
    }

}

public class RuntimeEx {
    public static void main(String[] args) {
//        tharakfather obj1=new tharakfather();
//        tharak obj2=new tharak();
        tharakfather obj = new tharak();
        obj.ladhu();


    }
}
/*
tharakfather obj=new tharak();
reference                actual object

 */