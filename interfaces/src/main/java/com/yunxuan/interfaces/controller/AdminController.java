package com.yunxuan.interfaces.controller;

import com.yunxuan.application.service.OrderAppService;
import com.yunxuan.common.R;
import com.yunxuan.domain.entity.Order;
import com.yunxuan.domain.entity.Product;
import com.yunxuan.domain.repository.CouponRepository;
import com.yunxuan.domain.repository.ProductRepository;
import com.yunxuan.domain.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理端接口：数据看板与运营概览。
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final ProductRepository products;
    private final UserRepository users;
    private final OrderAppService orderApp;
    private final CouponRepository coupons;

    public AdminController(ProductRepository products, UserRepository users,
                           OrderAppService orderApp, CouponRepository coupons) {
        this.products = products;
        this.users = users;
        this.orderApp = orderApp;
        this.coupons = coupons;
    }

    @GetMapping("/stats")
    public R<Map<String, Object>> stats() {
        List<Order> all = orderApp.listAll();
        BigDecimal revenue = all.stream()
                .filter(o -> o.getStatus() == com.yunxuan.domain.order.OrderStatus.PAID
                        || o.getStatus() == com.yunxuan.domain.order.OrderStatus.SHIPPED)
                .map(Order::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("users", users.findAll().size());
        m.put("products", products.findAll().size());
        m.put("orders", all.size());
        m.put("revenue", revenue);
        m.put("coupons", coupons.findAll().size());
        return R.ok(m);
    }

    @GetMapping("/products")
    public R<List<Product>> products() {
        return R.ok(products.findAll());
    }
}
