package pr5;

public class Main {
    public static void main(String[] args) {
        Payment p = new UpiPayment();
        p.pay(500);
        p=new CardPayment();
        p.pay(1000);
    }
}