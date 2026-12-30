package week4;

class student{
    int sid;

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid>0) {
            this.sid = sid;
        }
    }

    String sname;
}


public class encapsulationex {
    public static void main(String[] args) {
        student obj=new student();
        obj.sname="tharak";



    }
}
/*
Encapsulation

Binding data & methods together in a single entity
(to protect data through methods)

keep variables private,
access variables through methods(which are public)
 */