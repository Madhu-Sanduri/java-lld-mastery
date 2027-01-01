package day08;

public class BuilderPattern {

    private final String customerAccountNumber;
    private final String customerFirstName;
    private final String customerLastName;
    private final String customerPhoneNumber;
    private final String customerAddress;

    private BuilderPattern(Builder builder){
        this.customerAccountNumber=builder.customerAccountNumber;
        this.customerFirstName=builder.customerFirstName;
        this.customerLastName=builder.customerLastName;
        this.customerPhoneNumber=builder.customerPhoneNumber;
        this.customerAddress=builder.customerAddress;
    }


    public static class Builder{

        private final String customerAccountNumber;
        private final String customerFirstName;
        private final String customerLastName;
        private String customerPhoneNumber;
        private  String customerAddress;

        public Builder(String customerAccountNumber, String customerFirstName, String customerLastName) {
            this.customerAccountNumber = customerAccountNumber;
            this.customerFirstName = customerFirstName;
            this.customerLastName = customerLastName;
        }

        public Builder customerPhoneNumber(String customerPhoneNumber){
            this.customerPhoneNumber=customerPhoneNumber;
            return this;
        }
    }

    public static void main(String[] args) {

    }
}
