package pr4;

abstract class Payment {

    abstract void pay(double amount);

    public void receipt() {
        System.out.println("Payment successful");
    }
}

