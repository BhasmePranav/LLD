package structural.proxy;

public class BankAccount implements Account{

    private int balance;

    public BankAccount(int balance)
    {
        this.balance = balance;
    }

    public int getBalance()
    {
        return balance;
    }

    @Override
    public void pay(int amount) {
        balance -= amount;
        System.out.println("Current Balance is : "+balance);
    }
}
