package week7;

interface Payment {
    void pay();
}

class UPI implements Payment {
    @Override
    public void pay() {
        System.out.println("UPI paymenyt");
    }
}
class Cash implements Payment {
    @Override
    public void pay() {
        System.out.println("Cash payment");
    }
}

public class interfaceExample2 {
    public static void main(String[] args) {
        Payment U = new UPI();
        Payment C = new Cash();


        U.pay();
        C.pay();

    }
}




