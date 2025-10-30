public class DebitCardPayment extends CardPayment{

    public Double availableBalance;

    public DebitCardPayment(Double amount, String currency , String status, String cardNumber , String cardHolderName,
                            String expiryDate , Double availableBalance){
        super(amount,currency,status,cardNumber,cardHolderName,expiryDate);
        this.availableBalance = availableBalance;
    }
    @Override
    public void processPayment() {
        System.out.println("Debiting from account balance " + this.availableBalance + " for amount " + this.amount);
    }
    public void checkSufficientBalance(){
        System.out.println("Cheking if balance covers amount");
    }
}
