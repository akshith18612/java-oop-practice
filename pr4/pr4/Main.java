package pr4;

public class Main {

    public static void main(String[] args) {

        Payment p = new UpiPayment();
        p.pay(500);
        p.receipt();

        System.out.println("----------------");

        p = new CardPayment();
        p.pay(1000);
        p.receipt();
    }
}