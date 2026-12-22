package pr3;

public class main {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.start();

        v = new Bike();
        v.start();
    }
}