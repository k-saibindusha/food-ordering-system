package com.codewithgab.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codewithgab.store.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {

}