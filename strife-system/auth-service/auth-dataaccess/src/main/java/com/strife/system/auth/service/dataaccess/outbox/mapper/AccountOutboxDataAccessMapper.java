package com.strife.system.auth.service.dataaccess.outbox.mapper;

import org.springframework.stereotype.Component;

import com.strife.system.outbox.model.OutboxMessage;
import com.strife.system.auth.service.dataaccess.outbox.entity.AccountOutboxEntity;

@Component
public class AccountOutboxDataAccessMapper {

    public AccountOutboxEntity accountOutboxMessageToEntity(OutboxMessage message) {
        return AccountOutboxEntity.builder()
                .id(message.id())
                .aggregateId(message.aggregateId())
                .type(message.type())
                .payload(message.payload())
                .outboxStatus(message.status())
                .createdAt(message.createdAt())
                .processedAt(message.processedAt())
                .retryCount(message.retryCount())
                // null on a new message -> Hibernate inserts; carried over on update -> optimistic lock check
                .version(message.version())
                .build();
    }

    public OutboxMessage accountOutboxEntityToMessage(AccountOutboxEntity entity) {
        return OutboxMessage.builder()
                .id(entity.getId())
                .aggregateId(entity.getAggregateId())
                .type(entity.getType())
                .payload(entity.getPayload())
                .status(entity.getOutboxStatus())
                .createdAt(entity.getCreatedAt())
                .processedAt(entity.getProcessedAt())
                .retryCount(entity.getRetryCount())
                .version(entity.getVersion())
                .build();
    }
}
