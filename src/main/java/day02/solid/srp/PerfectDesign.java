package day02.solid.srp;

public class PerfectDesign {

    public void savePayment(){
        System.out.println("Payment is processing...");
    }
}

class NotificationClass{
    public void sendEmails(){
        System.out.println("Notifications are ready...");
    }
}

class InvoiceService{
    public void generateInvoice(){
        System.out.println("Invoice are ready...");
    }
}
