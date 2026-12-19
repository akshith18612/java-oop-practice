package pr2;

public class main {
    public static void main(String[] args) {
        BankAccount user1=new BankAccount(100000);
        System.out.println(user1.getBalance());
        user1.deposit(100000);
        System.out.println(user1.getBalance());
        user1.withdraw(100000);
        System.out.println(user1.getBalance());

    }
}
