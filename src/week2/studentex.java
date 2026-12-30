package week2;

import java.util.Arrays;

class student2{
    int id;
    String name;
    public student2(int id,String name){
        this.id=id;
        this.name=name;
    }
}

public class studentex {
    public static void main(String[] args) {
        student2 obj=new student2(1,"gurunath");
        System.out.println(obj.name);
        System.out.println(obj.id);

    }
}