package com.yunxuan.domain.entity;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户实体。
 */
@Data
@Builder
public class User {
    private String id;
    private String phone;
    private String nickname;
    private String avatar;
    private int level;
    private int points;
    private LocalDateTime createTime;
}
