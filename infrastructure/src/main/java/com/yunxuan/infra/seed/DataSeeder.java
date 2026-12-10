package com.yunxuan.infra.seed;

import com.yunxuan.common.util.IdWorker;
import com.yunxuan.domain.entity.*;
import com.yunxuan.domain.repository.*;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * 造数引擎。系统启动时自动生成一批逼真的演示数据，
 * 让客户打开即有内容，无需数据库与外部依赖。
 *
 * 采用 Builder 模式构造聚合，数据分布经过设计：
 * 商品覆盖多品类、订单覆盖多状态、用户覆盖多等级。
 */
@Component
public class DataSeeder {
    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);
    private final Random random = new Random(2026L);

    private final ProductRepository products;
    private final UserRepository users;
    private final OrderRepository orders;
    private final CouponRepository coupons;

    public DataSeeder(ProductRepository products, UserRepository users,
                      OrderRepository orders, CouponRepository coupons) {
        this.products = products;
        this.users = users;
        this.orders = orders;
        this.coupons = coupons;
    }

    @PostConstruct
    public void seed() {
        seedProducts();
        seedUsers();
        seedCoupons();
        seedOrders();
        log.info("[DataSeeder] done. products={}, users={}, coupons={}, orders={}",
                products.findAll().size(), users.findAll().size(),
                coupons.findAll().size(), orders.findAll().size());
    }

    private void seedProducts() {
        String[][] catalog = {
                {"数码电子", "📱", "旗舰智能手机 Pro", "6.7英寸 OLED 屏，5000mAh 大电池"},
                {"数码电子", "💻", "轻薄笔记本 Air", "14英寸 2.8K 屏，仅重 1.2kg"},
                {"数码电子", "🎧", "降噪蓝牙耳机", "主动降噪，续航 30 小时"},
                {"家用电器", "🧊", "风冷无霜冰箱", "对开门大容量，一级能效"},
                {"家用电器", "🧺", "滚筒洗衣机", "10kg 大容量，除菌洗"},
                {"家用电器", "💡", "智能护眼台灯", "无频闪，三档色温"},
                {"服饰鞋包", "👕", "纯棉基础款T恤", "精梳棉，亲肤透气"},
                {"服饰鞋包", "👟", "轻量跑步鞋", "回弹中底，透气网面"},
                {"服饰鞋包", "🎒", "通勤双肩包", "防泼水，多隔层"},
                {"食品生鲜", "☕", "精品挂耳咖啡", "云南小粒，10包装"},
                {"食品生鲜", "🍎", "应季水果礼盒", "产地直发，新鲜到家"},
                {"美妆个护", "🧴", "氨基酸洗面奶", "温和不刺激，敏感肌可用"},
        };
        for (String[] row : catalog) {
            String cat = row[0];
            double base = 99 + random.nextInt(20) * 50;
            Product p = Product.builder()
                    .id(IdWorker.next("P"))
                    .name(row[2])
                    .categoryId(cat)
                    .price(BigDecimal.valueOf(base).setScale(2, java.math.RoundingMode.HALF_UP))
                    .originPrice(BigDecimal.valueOf(base * 1.3).setScale(2, java.math.RoundingMode.HALF_UP))
                    .emoji(row[1])
                    .description(row[3])
                    .notice("正品保障 · 七天无理由退换 · 全国联保")
                    .specs(List.of("标准版", "豪华版", "尊享版"))
                    .tag(random.nextBoolean() ? "热卖" : "新品")
                    .stock(50 + random.nextInt(200))
                    .sales(random.nextInt(3000))
                    .status(1)
                    .build();
            products.save(p);
        }
    }

    private void seedUsers() {
        String[] names = {"张伟", "李娜", "王强", "刘洋", "陈静", "赵敏"};
        for (int i = 0; i < names.length; i++) {
            User u = User.builder()
                    .id(IdWorker.next("U"))
                    .phone("138" + String.format("%08d", 10000000 + i))
                    .nickname(names[i])
                    .avatar(names[i].substring(0, 1))
                    .level(1 + random.nextInt(5))
                    .points(random.nextInt(5000))
                    .createTime(LocalDateTime.now().minusDays(random.nextInt(180)))
                    .build();
            users.save(u);
        }
    }

    private void seedCoupons() {
        coupons.save(Coupon.builder().id("cp1").name("满100减20").type("FULL_REDUCTION")
                .threshold(BigDecimal.valueOf(100)).value(BigDecimal.valueOf(20))
                .expireTime(LocalDateTime.now().plusDays(30)).build());
        coupons.save(Coupon.builder().id("cp2").name("满300减80").type("FULL_REDUCTION")
                .threshold(BigDecimal.valueOf(300)).value(BigDecimal.valueOf(80))
                .expireTime(LocalDateTime.now().plusDays(30)).build());
        coupons.save(Coupon.builder().id("cp3").name("9折券").type("DISCOUNT")
                .threshold(BigDecimal.valueOf(50)).value(BigDecimal.valueOf(0.1))
                .expireTime(LocalDateTime.now().plusDays(15)).build());
    }

    private void seedOrders() {
        List<User> us = users.findAll();
        List<Product> ps = products.findAll();
        if (us.isEmpty() || ps.isEmpty()) return;
        String[] statuses = {"pending", "paid", "paid", "finished", "closed"};
        for (int i = 0; i < 24; i++) {
            User u = us.get(random.nextInt(us.size()));
            List<OrderItem> items = new ArrayList<>();
            int n = 1 + random.nextInt(3);
            for (int j = 0; j < n; j++) {
                Product p = ps.get(random.nextInt(ps.size()));
                items.add(OrderItem.builder()
                        .productId(p.getId()).productName(p.getName()).emoji(p.getEmoji())
                        .price(p.getPrice()).qty(1 + random.nextInt(3)).build());
            }
            Order o = Order.create(u.getId(), items, null);
            String st = statuses[random.nextInt(statuses.length)];
            if (!"pending".equals(st)) {
                o.markPaid("QY" + IdWorker.next(""));
                o.setStatus(com.yunxuan.domain.order.OrderStatus.valueOf(
                        "finished".equals(st) ? "SHIPPED" : "PAID"));
            } else {
                o.setStatus(com.yunxuan.domain.order.OrderStatus.CREATED);
            }
            orders.save(o);
        }
    }
}
