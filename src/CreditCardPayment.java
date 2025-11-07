import java.time.LocalDate;

public class CreditCardPayment extends CardPayment implements Discount{

    public double creditLimit;
    public double discountedAmount;


    public CreditCardPayment(Double amount, String currency , String status, String cardNumber , String cardHolderName,
                             LocalDate expiryDate , Double creditLimit, String referenceId){
        super(amount,currency,status,cardNumber,cardHolderName,expiryDate,referenceId);
        this.creditLimit = creditLimit;
        this.discountedAmount = amount;
    }

    @Override
    public void processPayment() {
        System.out.println("Charging credit card with limit " + this.creditLimit + "for amount " + this.amount);
        this.status = "COMPLETED";
    }

    public void applyInterest(){
        System.out.println("Applying interest if payment is not settled by due date");
    }
    @Override
    public double applyDiscount(double percent) {
        this.discountedAmount = this.amount * (1 - (percent /100));
        System.out.println("Discount of "+ percent + " applied. New amount : " + this.discountedAmount);
        return this.discountedAmount ;
    }

    @Override
    public double finalAmount() {
        return this.discountedAmount;
    }
}
