package week2;
class cricket{
    int overs;
    void bowling(){
        if (overs%2 ==0 ) {
            System.out.println("bumarh is bowling");
        }
        else {
            System.out.println(" is bowling");
        }
    }

}

public class patterns{
    public static void main(String[] args) {
        cricket obj=new cricket();
        obj.overs=50;
        obj.bowling();

    }
}
