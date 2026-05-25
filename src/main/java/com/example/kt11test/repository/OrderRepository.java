package com.example.kt11test.repository;

import com.example.kt11test.model.Order;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository {
    void save(Order order);
}
