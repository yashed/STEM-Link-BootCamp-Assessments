public class BankTransfer extends Payment {

    public String bankName;
    public String accountNumber;


    public BankTransfer(Double amount, String currency , String status , String bankName , String accountNumber ,
                        String referenceCode){
        super(amount,currency,status,referenceCode);
        this.bankName = bankName;
        this.accountNumber = accountNumber;
    }
    @Override
    public void processPayment() {
        System.out.println("Initiating bank transfer to "+ this.bankName +
                " using account " + this.accountNumber +
                " with reference " + this.referenceId);
        super.markAsComplete();
    }
    @Override
    public boolean validate(){
        boolean valid = bankName != null && !bankName.isEmpty() && accountNumber.length() >=5;
        System.out.println("Validating Bank Transfer : "+ valid);
        return valid;
    }
}
