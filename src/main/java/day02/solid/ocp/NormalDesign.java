package day02.solid.ocp;

public class NormalDesign {

    public void pay(String paymentType,Double amount){

        if(paymentType.equalsIgnoreCase("UPI")){
            System.out.println("UPI payment...");
        }

        else if(paymentType.equalsIgnoreCase("Credit Card")){
            System.out.println("Credit card payment...");
        }
        //
    }
}
