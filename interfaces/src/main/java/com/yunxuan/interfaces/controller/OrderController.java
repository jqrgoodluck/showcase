package com.yunxuan.interfaces.controller;

import com.yunxuan.application.service.OrderAppService;
import com.yunxuan.common.R;
import com.yunxuan.domain.entity.Order;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 订单接口。
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderAppService orders;

    public OrderController(OrderAppService orders) {
        this.orders = orders;
    }

    @PostMapping
    public R<Order> create(@RequestBody Map<String, Object> body) {
        String userId = String.valueOf(body.get("userId"));
        String couponId = body.get("couponId") == null ? null : String.valueOf(body.get("couponId"));
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> raw = (List<Map<String, Object>>) body.get("items");
        List<OrderAppService.CartLine> lines = raw.stream()
                .map(m -> new OrderAppService.CartLine(
                        String.valueOf(m.get("productId")),
                        Integer.parseInt(String.valueOf(m.getOrDefault("qty", 1)))))
                .toList();
        return R.ok(orders.create(userId, lines, couponId));
    }

    @PostMapping("/{id}/pay")
    public R<Order> pay(@PathVariable String id) {
        return R.ok(orders.pay(id));
    }

    @GetMapping("/user/{userId}")
    public R<List<Order>> byUser(@PathVariable String userId) {
        return R.ok(orders.listByUser(userId));
    }

    @GetMapping
    public R<List<Order>> all() {
        return R.ok(orders.listAll());
    }
}
