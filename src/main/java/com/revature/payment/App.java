package com.revature.payment;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        PaymentProcessor creditPayment = context.getBean("creditCardPayment", PaymentProcessor.class);
        System.out.println(creditPayment.pay());
        
        PaymentProcessor payPalPayment = context.getBean("payPalPayment", PaymentProcessor.class);
        System.out.println(payPalPayment.pay());

        ((ClassPathXmlApplicationContext)context).close();
    }
}
