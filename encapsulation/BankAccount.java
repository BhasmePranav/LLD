public class BankAccount {

    private String name;
    private String accountNumber;
    private Double balance;

    public BankAccount(String name, String accountNumber, Double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }


    public String getAccountNumber() {
        return accountNumber;
    }

    public Double getBalance() {
        return balance;
    }


    public Double checkBalance()
    {
        return getBalance();
    }

    public void withdrawal(double amount)
    {
        if(amount > 0 && amount <= balance)
        {
            Double updatedBal = getBalance() - amount;
            balance = updatedBal;
        }
        //sysout should not be in method it should be in main class
        System.out.println("Current Balance is :"+getBalance());
    }

    public void deposit(double amount)
    {
        if(amount > 0)
        {
            Double updatedBal = getBalance() + amount;
            balance = updatedBal;
        }
        System.out.println("Current Balance is :"+getBalance());
    }
}
