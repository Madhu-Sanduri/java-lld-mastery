package day01.oops.polymorphism;

public class UPI implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Your UPI payment for: "+ amount+" Success");
    }

    @Override
    public void refundMoney(double amount) {
        System.out.println("UPI refund started..");
    }
}
