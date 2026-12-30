package week4;

import java.util.Arrays;

class googleaccount{
    public googleaccount(int id, String pwd) {
        this.id = id;
        this.pwd = pwd;
    }

    int id;
    public int getId() {
        return id;
    }

    public void setPwd(String pwd) {
        this.pwd = pwd;
    }

    String pwd;
}

public class googleex {
    public static void main(String[] args) {
        googleaccount obj=new googleaccount(101,"1234");
        obj.setPwd("2007");
        System.out.println(obj.pwd);

    }
}
