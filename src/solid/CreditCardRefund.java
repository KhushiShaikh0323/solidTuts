package solid;

public class CreditCardRefund implements Refundable{

    @Override
    public void refund(double amount) {
        System.out.println("Refunded "+amount+ "to credit card.");
    }
}
