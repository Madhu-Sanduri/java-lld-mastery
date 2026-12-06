package day01.oops.encapsulation;

public class BankAccount {

    private static  Long CURRENT_ACCOUNT_COUNT=1L;

    private Long customerAccountNumber;
    private String customerFirstName;
    private String customerLastName;
    private Long customerAge;

    public BankAccount() {
    }

    public BankAccount(Long customerAccountNumber, String customerFirstName, String customerLastName, Long customerAge) {
        this.customerAccountNumber = customerAccountNumber;
        this.customerFirstName = customerFirstName;
        this.customerLastName = customerLastName;
        this.customerAge = customerAge;
    }

    public String createBankAccount(String customerFirstName,String customerLastName,Long customerAge){
        if(customerFirstName.length()<=0 || customerLastName.length()<=0 || customerAge<0)
            return "Please check valid and give me valid data";

        else{
            this.customerAccountNumber=bankAccountNumber();
        }

        return customerAccountNumber + " Is your new bank account number";
    }

    public Long bankAccountNumber(){
        Long acc= CURRENT_ACCOUNT_COUNT;
        CURRENT_ACCOUNT_COUNT++;
        return acc;
    }


    static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        String madhuOutput=bankAccount.createBankAccount("Madhu","Sanduri",25L);
        System.out.println(madhuOutput);
        String vijayaOutput=bankAccount.createBankAccount("Vijaya","Sanduri",24L);
        System.out.println(vijayaOutput);
    }
}
