package structural.proxy;

public class CreditCard implements Account{

    private final Account account;
    private final int limit;

    public CreditCard(Account account, int limit)
    {
        this.account = account;
        this.limit = limit;
    }

    public int getBalance()
    {
        return account.getBalance();
    }

    @Override
    public void pay(int amount) {
        if(amount <= limit)
        {
            if(account.getBalance() >= amount) {
                account.pay(amount);
                System.out.println("Paid amount : " + amount);
            }
            else System.out.println("Transaction denied");
        }
    }
}
