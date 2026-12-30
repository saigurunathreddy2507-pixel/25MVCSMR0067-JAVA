package week4;
class tiger{
    void eat(){
        System.out.println("simple eating");
    }
    void eat(String chicken){
        System.out.println(chicken);
    }
    void eat(int water){
        System.out.println(water);
    }
}

public class polymorphism_animalex {
    public static void main(String[] args) {
        tiger obj=new tiger();
        obj.eat();
        obj.eat("vinay");
        obj.eat(10);
    }
}