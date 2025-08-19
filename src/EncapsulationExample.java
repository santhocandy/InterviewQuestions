
// 1)

class Account{
    private double balance;

    public double getBalance(){
        return this.balance;
    }

    public void deposit(double amount){
        this.balance = balance + amount;
    }
}

public class EncapsulationExample extends Account{
    public static void main(String[] args) {
        Account account = new Account();
        account.deposit(1000);
        System.out.println(account.getBalance());
        account.deposit(100);
        System.out.println(account.getBalance());
    }
}
