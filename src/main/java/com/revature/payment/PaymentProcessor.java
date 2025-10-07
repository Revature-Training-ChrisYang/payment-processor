package com.revature.payment;

public class PaymentProcessor {
    private IPayment payment;

    public PaymentProcessor() {}

    public PaymentProcessor(IPayment payment) {
        this.payment = payment;
    }

    public void setPayment(IPayment payment) {
        this.payment = payment;
    }

    public double pay()
    {
        return payment.pay();
    }
}
