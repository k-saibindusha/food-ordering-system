package com.codewithgab.store.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.codewithgab.store.dto.OrderRequest;
import com.codewithgab.store.dto.OrderResponse;
import com.codewithgab.store.service.OrderService;

@RestController
public class HomeController {

    @Autowired
    private OrderService orderService;
    private List<OrderResponse> orders = new ArrayList<>();

    @PostMapping("/placeOrder")
    public OrderResponse placeOrder(@RequestBody OrderRequest request) {

        OrderResponse order = orderService.placeOrder(request);

        orders.add(order);

        return order;
    }
    @GetMapping("/getOrder")
    public Object getOrder() {

        if(orders.isEmpty()) {
            return "No orders placed yet";
        }

        return orders;
    }
  
    @PutMapping("/updateOrder")
    public Object updateOrder(@RequestBody OrderRequest request) {

        if(orders.isEmpty()) {
            return "No orders available to update";
        }

        OrderResponse updatedOrder = orderService.placeOrder(request);

        orders.set(orders.size() - 1, updatedOrder);

        return updatedOrder;
    }
        @DeleteMapping("/cancelOrder")
        public String cancelOrder() {

            return "Order cancelled successfully";
        }
        }