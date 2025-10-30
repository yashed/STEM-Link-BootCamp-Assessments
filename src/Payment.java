public class Payment {
    public Double amount;
    public String currency;
    public String status;

    public Payment(Double amount, String currency , String status){
        this.amount = amount ;
        this.currency = currency;
        this.status = status;

    }
    public void processPayment(){
        System.out.println("Processing generic payment...");
    }
    public String generateReceipt(){
        System.out.println("Receipt for amount X currency Y");
        return "Receipt for amount X currency Y";
    }
    public void markAsComplete(){
        //change the status to COMPLETED
        this.status = "COMPLETED";
    }

    //getter and setter methods
    public Double getAmount(){
        System.out.println("The Amount is = "+ this.amount);
        return this.amount;
    }
    public void setAmount(Double amount){
        this.amount = amount;
    }

    public String getCurrency(){
        System.out.println("The Currency is = "+ this.currency);
        return this.currency;
    }
    public void setCurrency(String currency){
        this.currency = currency;
    }

    public String getstatus(){
        System.out.println("The status is = "+ this.status);
        return this.currency;
    }
    public void setStatus(){
        this.status = status;
    }

}
