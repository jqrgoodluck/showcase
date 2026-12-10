package com.yunxuan.infra.repo;

import com.yunxuan.domain.entity.User;
import com.yunxuan.domain.repository.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class InMemoryUserRepository
        extends InMemoryRepository<User, String>
        implements UserRepository {

    public InMemoryUserRepository() {
        super(User::getId);
    }

    @Override
    public Optional<User> findByPhone(String phone) {
        return findAll().stream()
                .filter(u -> phone.equals(u.getPhone()))
                .findFirst();
    }
}
