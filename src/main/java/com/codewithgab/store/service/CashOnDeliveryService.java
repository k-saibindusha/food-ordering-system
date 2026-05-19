package com.codewithgab.store.service;

import org.springframework.stereotype.Service;

@Service("cod")
public class CashOnDeliveryService implements PaymentService {

    @Override
    public void pay(double amount) {

        System.out.println("Cash on Delivery selected: " + amount);
    }
}