package com.yunxuan.infra.repo;

import com.yunxuan.domain.entity.Order;
import com.yunxuan.domain.repository.OrderRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryOrderRepository
        extends InMemoryRepository<Order, String>
        implements OrderRepository {

    public InMemoryOrderRepository() {
        super(Order::getId);
    }

    @Override
    public List<Order> findByUser(String userId) {
        return findAll().stream()
                .filter(o -> userId.equals(o.getUserId()))
                .toList();
    }
}
