package com.yunxuan.domain.repository;

import com.yunxuan.domain.entity.User;

import java.util.Optional;

public interface UserRepository {
    User save(User user);
    java.util.List<User> findAll();
    Optional<User> findByPhone(String phone);
    Optional<User> findById(String id);
}
