package com.yunxuan.application.service;

import com.yunxuan.common.util.IdWorker;
import com.yunxuan.domain.entity.User;
import com.yunxuan.domain.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * 认证用例。演示版用手机号+固定验证码登录，自动注册。
 */
@Service
public class AuthAppService {
    private final UserRepository users;

    public AuthAppService(UserRepository users) {
        this.users = users;
    }

    public String sendCode(String phone) {
        return "1234";
    }

    public User login(String phone, String code) {
        if (!"1234".equals(code)) {
            throw new com.yunxuan.common.BizException(1002, "验证码错误");
        }
        Optional<User> found = users.findByPhone(phone);
        if (found.isPresent()) return found.get();
        User u = User.builder()
                .id(IdWorker.next("U"))
                .phone(phone)
                .nickname("用户" + phone.substring(Math.max(0, phone.length() - 4)))
                .level(1).points(0)
                .createTime(LocalDateTime.now())
                .build();
        return users.save(u);
    }
}
