package com.codewithgab.store.service;

import org.springframework.stereotype.Service;

@Service("stripe")
public class StripePaymentService implements PaymentService {

    @Override
    public void pay(double amount) {

        System.out.println("Payment done using Stripe: " + amount);
    }
}