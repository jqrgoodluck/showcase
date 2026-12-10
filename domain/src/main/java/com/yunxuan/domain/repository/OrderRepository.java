package com.yunxuan.domain.repository;

import com.yunxuan.domain.entity.Order;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(String id);
    List<Order> findByUser(String userId);
    List<Order> findAll();
}
