package com.yunxuan.domain.event;

import java.time.LocalDateTime;

/**
 * 领域事件标记接口。
 */
public interface DomainEvent {
    String eventId();
    LocalDateTime occurredAt();
}
