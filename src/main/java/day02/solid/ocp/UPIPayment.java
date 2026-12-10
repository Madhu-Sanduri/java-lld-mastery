package day02.solid.ocp;

public class UPIPayment implements PaymentService{

    @Override
    public void pay(double amount) {
        System.out.println("UPI Payment logic...");
    }
}
