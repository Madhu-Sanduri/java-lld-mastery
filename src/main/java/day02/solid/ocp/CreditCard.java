package day02.solid.ocp;

public class CreditCard implements PaymentService{
    @Override
    public void pay(double amount) {
        System.out.println("Credit card payment logic...");
    }
}
