import java.time.LocalDate;
import java.util.Date;

public class CardPayment extends Payment{

    public String cardNumber;
    public String cardHolderName;
    public LocalDate expiryDate;

    public CardPayment(Double amount, String currency , String status, String cardNumber , String cardHolderName,
                       LocalDate expiryDate, String referenceId){
        super(amount,currency,status,referenceId);
        this.cardNumber = cardNumber;
        this.cardHolderName =  cardHolderName;
        this.expiryDate = expiryDate;
    }
    @Override
    public void processPayment() {
        System.out.println("Authorizing card payment for " + this.cardHolderName);
    }

    @Override
    public boolean validate() {
        System.out.println("Validating card number format");
        boolean valid = this.cardNumber != null && !this.cardNumber.isEmpty() && this.expiryDate.isBefore(LocalDate.now())
                && this.cardNumber.length() >= 12;
        System.out.println("Validating Card Payment for " + this.cardHolderName + " : " + valid);
        return valid;
    }
}
