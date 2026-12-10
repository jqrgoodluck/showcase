package com.yunxuan.infra.repo;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/**
 * 内存仓储基类。演示版用 ConcurrentHashMap 替代数据库，
 * 生产环境只需替换为 MyBatis/JPA 实现，领域层无需改动。
 */
public abstract class InMemoryRepository<T, ID> {
    protected final Map<ID, T> store = new ConcurrentHashMap<>();
    protected final Function<T, ID> idExtractor;

    protected InMemoryRepository(Function<T, ID> idExtractor) {
        this.idExtractor = idExtractor;
    }

    public T save(T entity) {
        store.put(idExtractor.apply(entity), entity);
        return entity;
    }

    public Optional<T> findById(ID id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<T> findAll() {
        return List.copyOf(store.values());
    }

    public void clear() {
        store.clear();
    }
}
