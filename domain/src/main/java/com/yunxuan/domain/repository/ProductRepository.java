package com.yunxuan.domain.repository;

import com.yunxuan.domain.entity.Product;

import java.util.List;
import java.util.Optional;

/**
 * 商品仓储端口。领域层只依赖接口，具体实现由 infrastructure 层提供，
 * 体现依赖倒置原则（DIP）。
 */
public interface ProductRepository {
    List<Product> findAll();
    Optional<Product> findById(String id);
    List<Product> search(String keyword);
    List<Product> findByCategory(String categoryId);
    Product save(Product product);
}
