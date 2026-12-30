package week2;
class bank{
    int amount;
    void deposit(int a){
        this.amount=this.amount+a;
    }
    void withdrawl(int b){
        if (b<amount){
            this.amount = this.amount - b;
        }
        else{
            System.out.println("insuffient balance");
        }
    }
    void checkbalance(){
        System.out.println(amount);
    }
}

public class bankexample {
    public static void main(String[] args) {
        bank obj=new bank();
        obj.amount=20000;
        obj.deposit(1000);
        obj.withdrawl(200000);
        obj.checkbalance();

    }
}