public class Cashier {

    public static void main(String[] args) {

        BankAccount ba = new BankAccount("Pranav","1234567890", 100000.0);
        System.out.println("Current Balance is :"+ba.getBalance());


        ba.deposit(50000);

        ba.withdrawal(90000);

        ba.deposit(0);

    }



}
