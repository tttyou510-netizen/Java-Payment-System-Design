package my;

import com.sun.source.tree.ContinueTree;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.*;

public abstract class Main {
    static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        IpaymentProcessor Payment=new CreditCardPayment();
        Payment.processPayment(100,Currency.USD);

    }
}