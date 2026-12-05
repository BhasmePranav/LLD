public class UPIPayment implements PaymentProcessor{


    @Override
    public void pay() {
        System.out.println("Paid Via UPI Payments");
    }
}
