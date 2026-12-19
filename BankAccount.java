package pr2;

class BankAccount {
    private double balance;
    BankAccount(double balance){
     this.balance=balance;
    }
   public void deposit(double amount){
      this.balance+=amount;
   }
public void withdraw(double amount){
     if(this.balance>0 && this.balance>=amount){
            this.balance-=amount;        
    }
}
public double getBalance() {
    return balance;
}
public void displayMessage() {
    System.out.println("Welcome to Bank Account");
}

}
