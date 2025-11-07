import java.time.LocalDate;

public class DebitCardPayment extends CardPayment implements Discount{

    public double availableBalance;
    public double discountedAmount;

    public DebitCardPayment(Double amount, String currency , String status, String cardNumber , String cardHolderName,
                            LocalDate expiryDate , Double availableBalance, String referenceId){
        super(amount,currency,status,cardNumber,cardHolderName,expiryDate,referenceId);
        this.availableBalance = availableBalance;
    }
    @Override
    public void processPayment() {
        if(this.availableBalance > this.discountedAmount){
            System.out.println("Debiting from account balance " + this.availableBalance + " for amount " + this.amount);
            this.availableBalance -= this.discountedAmount;
            this.status = "COMPLETED";
        }
        else{
            System.out.println("Insufficient Balance For Payment");
            this.status = "FAILED";
        }

    }
    public void checkSufficientBalance(){
        System.out.println("Cheking if balance covers amount");
    }

    @Override
    public double applyDiscount(double percent) {
       this.discountedAmount = amount * (1 - (percent /100));
       System.out.println("Discount of " + percent + "% applied. New amount : " + this.discountedAmount);
       return this.discountedAmount;
    }

    @Override
    public double finalAmount() {
        return this.discountedAmount;
    }
}
