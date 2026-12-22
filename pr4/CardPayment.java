package pr4;

class CardPayment extends Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Card");
    }
}


