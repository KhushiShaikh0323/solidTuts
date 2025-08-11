import solid.InvoiceGenerator;
import solid.PaymentMethod;
import solid.PaymentProcessor;
import solid.UpiPayment;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PaymentMethod payment=new UpiPayment();
        PaymentProcessor processor=new PaymentProcessor(payment);

        processor.processPayment(400);
        InvoiceGenerator invoice=new InvoiceGenerator();
        invoice.generateInvoice("93e222");
    }
}