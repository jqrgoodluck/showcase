package com.yunxuan.infra.event;

import com.yunxuan.domain.event.DomainEvent;
import com.yunxuan.domain.event.DomainEventPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

/**
 * 基于 Spring 事件机制的领域事件发布器。
 * 使用 Spring 内建事件总线实现进程内发布/订阅。
 */
@Component
public class InMemoryEventPublisher implements DomainEventPublisher {
    private static final Logger log = LoggerFactory.getLogger(InMemoryEventPublisher.class);
    private final ApplicationEventPublisher springPublisher;

    public InMemoryEventPublisher(ApplicationEventPublisher springPublisher) {
        this.springPublisher = springPublisher;
    }

    @Override
    public void publish(DomainEvent event) {
        log.info("[DomainEvent] publish {} @ {}", event.eventId(), event.occurredAt());
        springPublisher.publishEvent(event);
    }
}
