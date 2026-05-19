package com.codewithgab.store.dto;

public class OrderResponse {

    private String orderId;
    private String message;
    private String foodName;
    private String restaurant;
    private double foodAmount;
    private double deliveryCharge;
    private double discount;
    private double totalAmount;
    private String paymentMethod;
    private String deliveryDate;
    private String orderStatus;

    public OrderResponse(String orderId,
                         String message,
                         String foodName,
                         String restaurant,
                         double foodAmount,
                         double deliveryCharge,
                         double discount,
                         double totalAmount,
                         String paymentMethod,
                         String deliveryDate,
                         String orderStatus) {

        this.orderId = orderId;
        this.message = message;
        this.foodName = foodName;
        this.restaurant = restaurant;
        this.foodAmount = foodAmount;
        this.deliveryCharge = deliveryCharge;
        this.discount = discount;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.deliveryDate = deliveryDate;
        this.orderStatus = orderStatus;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getMessage() {
        return message;
    }

    public String getFoodName() {
        return foodName;
    }

    public String getRestaurant() {
        return restaurant;
    }

    public double getFoodAmount() {
        return foodAmount;
    }

    public double getDeliveryCharge() {
        return deliveryCharge;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public String getOrderStatus() {
        return orderStatus;
    }
}