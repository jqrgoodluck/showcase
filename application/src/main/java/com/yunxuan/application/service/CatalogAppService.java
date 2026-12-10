package com.yunxuan.application.service;

import com.yunxuan.common.PageResult;
import com.yunxuan.domain.entity.Product;
import com.yunxuan.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 商品目录用例。负责编排查询逻辑与分页。
 */
@Service
public class CatalogAppService {
    private final ProductRepository products;

    public CatalogAppService(ProductRepository products) {
        this.products = products;
    }

    public List<Product> list(String categoryId, int pageNo, int pageSize) {
        List<Product> source = (categoryId == null || categoryId.isBlank())
                ? products.findAll()
                : products.findByCategory(categoryId);
        List<Product> sorted = source.stream()
                .filter(Product::onSale)
                .sorted((a, b) -> Integer.compare(b.getSales(), a.getSales()))
                .toList();
        return PageResult.of(sorted, pageNo, pageSize).getRecords();
    }

    public List<Product> search(String keyword) {
        return products.search(keyword);
    }

    public Product detail(String id) {
        return products.findById(id)
                .orElseThrow(() -> new com.yunxuan.common.BizException(
                        com.yunxuan.common.ResultCode.PRODUCT_NOT_FOUND));
    }

    public List<Product> related(String id) {
        Product p = detail(id);
        return products.findByCategory(p.getCategoryId()).stream()
                .filter(x -> !x.getId().equals(id))
                .limit(4).toList();
    }
}
