import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        LocalDate expiryDate = LocalDate.of(2028, 10, 15);
        Payable COD1 =  new CashOnDelivery(350.0,"LKR", "PENDING", "Avissawella" ,"TXN-1001");
        Payable BT1 = new BankTransfer(550.0,"LKR", "COMPLETED","HNB", "12220321","TXN-1002");
        Discount CCP1 = new CreditCardPayment(2350.50 , "LKR", "COMPLETED",
                "2134234565478976","Yashed" , expiryDate, 50000.0 , "TXN-1003");
        Discount DCP1 = new DebitCardPayment(1550.50 , "LKR", "COMPLETED",
                "2134234565478976","Yashed",expiryDate, 13000.0 , "TXN-1004");

        System.out.println("Payable Validation");
        COD1.validate();
        BT1.validate();

        System.out.println("\n\nCard Discount Demo");
        CCP1.applyDiscount(10);
        DCP1.applyDiscount(20);

        System.out.println("\n\nProcessing Payments");
        List<Payment> payments =  new ArrayList<>();
        payments.add((Payment) COD1);
        payments.add((Payment) BT1);
        payments.add((Payment) CCP1);
        payments.add((Payment) DCP1);

        for (Payment p : payments){
            p.processPayment();
            p.generateReceipt();
            System.out.println();
        }

    }
}