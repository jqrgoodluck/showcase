package com.yunxuan.interfaces.controller;

import com.yunxuan.application.service.AuthAppService;
import com.yunxuan.common.R;
import com.yunxuan.domain.entity.User;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 认证接口。
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthAppService auth;

    public AuthController(AuthAppService auth) {
        this.auth = auth;
    }

    @PostMapping("/send-code")
    public R<Map<String, Object>> sendCode(@RequestBody Map<String, String> body) {
        String phone = body.get("phone");
        String code = auth.sendCode(phone);
        return R.ok(Map.of("phone", phone, "code", code, "note", "演示模式，验证码直接返回"));
    }

    @PostMapping("/login")
    public R<Map<String, Object>> login(@RequestBody Map<String, String> body) {
        User u = auth.login(body.get("phone"), body.get("code"));
        return R.ok(Map.of("userId", u.getId(), "nickname", u.getNickname(),
                "token", "demo-token-" + u.getId()));
    }
}
