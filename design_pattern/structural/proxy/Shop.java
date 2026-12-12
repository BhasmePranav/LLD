package structural.proxy;

public class Shop {

    public static void main(String[] args) {

        Account account = new CreditCard(new BankAccount(10000), 8000);
        account.pay(7500);

    }
}
