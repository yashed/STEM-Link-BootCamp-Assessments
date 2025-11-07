public class CashOnDelivery extends Payment{

    public String deliveryAddress;

    public CashOnDelivery(Double amount, String currency , String status , String deliveryAddress, String referenceId){
        super(amount,currency,status,referenceId);
        this.deliveryAddress = deliveryAddress;
    }
    @Override
    public void processPayment() {
        System.out.println("Cash will be collected at delivery address = " + this.deliveryAddress);
        status = "PENDING";
    }
    @Override
    public boolean validate(){
        boolean valid = this.deliveryAddress != null && !deliveryAddress.isEmpty();
        System.out.println("Validating Cash On Delivery : " + valid);
        return valid;
    }
}
