import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        CashOnDelivery COD1 =  new CashOnDelivery(350.0,"LKR", "PENDING", "Avissawella");
        BankTransfer BT1 = new BankTransfer(550.0,"LKR", "COMPLETED","HNB", "12220321","RF221");
        CreditCardPayment CCP1 = new CreditCardPayment(2350.50 , "LKR", "COMPLETED","2134234565478976","Yashed" , "2028/09/09", 50000.0);
        DebitCardPayment DCP1 = new DebitCardPayment(1550.50 , "LKR", "COMPLETED","2134234565478976","Yashed","2028/09/09", 13000.0 );


        List<Payment> payments =  new ArrayList<>();
        payments.add(COD1);
        payments.add(BT1);
        payments.add(CCP1);
        payments.add(DCP1);

        for (Payment p : payments){
            p.processPayment();
            p.generateReceipt();
            System.out.println();
        }

    }
}