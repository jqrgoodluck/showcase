package com.yunxuan.infra.repo;

import com.yunxuan.domain.entity.Product;
import com.yunxuan.domain.repository.ProductRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryProductRepository
        extends InMemoryRepository<Product, String>
        implements ProductRepository {

    public InMemoryProductRepository() {
        super(Product::getId);
    }

    @Override
    public List<Product> search(String keyword) {
        String kw = keyword == null ? "" : keyword.toLowerCase();
        return findAll().stream()
                .filter(p -> p.getName().toLowerCase().contains(kw)
                        || (p.getDescription() != null && p.getDescription().toLowerCase().contains(kw)))
                .toList();
    }

    @Override
    public List<Product> findByCategory(String categoryId) {
        return findAll().stream()
                .filter(p -> categoryId.equals(p.getCategoryId()))
                .toList();
    }
}
