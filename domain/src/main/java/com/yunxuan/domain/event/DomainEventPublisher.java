package com.yunxuan.domain.event;

/**
 * 领域事件发布端口。
 */
public interface DomainEventPublisher {
    void publish(DomainEvent event);
}
