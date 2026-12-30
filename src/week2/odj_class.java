package week2;
class student{
    int roll_no=33;
    int age=19;

    void study(){
        System.out.println("studing");
    }

    void display(){
        System.out.println("student age is"+age);
        System.out.println("student roll number is"+roll_no);
    }
}
public class odj_class {
    public static void main(String[] args) {
        student odj=new student();
        odj.display();
        odj.study();
    }
}