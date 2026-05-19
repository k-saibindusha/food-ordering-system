package com.codewithgab.store.service;

import java.time.LocalDate;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.codewithgab.store.dto.OrderRequest;
import com.codewithgab.store.dto.OrderResponse;
import com.codewithgab.store.entity.Order;
import com.codewithgab.store.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    @Qualifier("paypal")
    private PaymentService paymentService;
    @Autowired
    private OrderRepository orderRepository;

    public OrderResponse placeOrder(OrderRequest request) {

        if(request.getFoodName() == null ||
           request.getFoodName().trim().isEmpty() ||
           request.getRestaurant() == null ||
           request.getRestaurant().trim().isEmpty()) {

            return new OrderResponse(
                    "ORD0000",
                    "Details are missing, order cancelled",
                    "",
                    "",
                    0,
                    0,
                    0,
                    0,
                    "",
                    "",
                    "Cancelled"
            );
        }

        if(request.getFoodName().matches(".*\\d.*")) {

            return new OrderResponse(
                    "ORD0000",
                    "Food name should not contain numbers",
                    "",
                    "",
                    0,
                    0,
                    0,
                    0,
                    "",
                    "",
                    "Cancelled"
            );
        }

        if(request.getRestaurant().matches(".*\\d.*")) {

            return new OrderResponse(
                    "ORD0000",
                    "Restaurant name should not contain numbers",
                    "",
                    "",
                    0,
                    0,
                    0,
                    0,
                    "",
                    "",
                    "Cancelled"
            );
        }

        double foodAmount = request.getPrice() * request.getQuantity();

        double deliveryCharge = 0;

        if(foodAmount < 499) {
            deliveryCharge = 99;
        }

        double discount = 0;

        if(foodAmount > 1000) {
            discount = foodAmount * 0.10;
        }

        double totalAmount = foodAmount + deliveryCharge - discount;

        paymentService.pay(totalAmount);

        Random random = new Random();

        int days = random.nextInt(5) + 1;

        LocalDate deliveryDate = LocalDate.now().plusDays(days);

        String orderId = "ORD" + (1000 + random.nextInt(9000));
        Order order = new Order();

        order.setFoodName(request.getFoodName());
        order.setRestaurant(request.getRestaurant());
        order.setPrice(request.getPrice());
        order.setQuantity(request.getQuantity());
        order.setPaymentMethod(request.getPaymentMethod());

        orderRepository.save(order);
        return new OrderResponse(
                orderId,
                "Order placed successfully",
                request.getFoodName(),
                request.getRestaurant(),
                foodAmount,
                deliveryCharge,
                discount,
                totalAmount,
                request.getPaymentMethod(),
                deliveryDate.toString(),
                "Preparing"
        );
    }}