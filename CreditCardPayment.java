package my;

import java.io.Console;

public class CreditCardPayment implements IpaymentProcessor {
    private int IDCard;


    @Override
    public void processPayment(double amount, Currency currency) {
        System.out.print("  Processing Credit Card Payment OF!:"+amount+" "+currency);
    }
}
