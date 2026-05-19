package com.codewithgab.store.service;

import org.springframework.stereotype.Service;

@Service("paypal")
public class PaypalPaymentService implements PaymentService {

    @Override
    public void pay(double amount) {

        System.out.println("Payment done using PayPal: " + amount);
    }
}