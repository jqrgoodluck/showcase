package com.yunxuan.interfaces.controller;

import com.yunxuan.application.service.CatalogAppService;
import com.yunxuan.common.R;
import com.yunxuan.domain.entity.Product;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品目录接口。
 */
@RestController
@RequestMapping("/api/catalog")
public class CatalogController {
    private final CatalogAppService catalog;

    public CatalogController(CatalogAppService catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/products")
    public R<List<Product>> products(@RequestParam(required = false) String categoryId,
                                     @RequestParam(defaultValue = "1") int pageNo,
                                     @RequestParam(defaultValue = "20") int pageSize) {
        return R.ok(catalog.list(categoryId, pageNo, pageSize));
    }

    @GetMapping("/products/{id}")
    public R<Product> detail(@PathVariable String id) {
        return R.ok(catalog.detail(id));
    }

    @GetMapping("/search")
    public R<List<Product>> search(@RequestParam String keyword) {
        return R.ok(catalog.search(keyword));
    }

    @GetMapping("/related/{id}")
    public R<List<Product>> related(@PathVariable String id) {
        return R.ok(catalog.related(id));
    }
}
