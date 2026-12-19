package com.strife.system.user.service.dataaccess.outbox.mapper;

import org.springframework.stereotype.Component;

import com.strife.system.user.service.application.service.outbox.model.UserOutboxMessage;
import com.strife.system.user.service.dataaccess.outbox.entity.UserOutboxEntity;

@Component
public class UserOutboxDataAccessMapper {

    public UserOutboxEntity userOutboxMessageToEntity(UserOutboxMessage message) {
        return UserOutboxEntity.builder()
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

    public UserOutboxMessage userOutboxEntityToMessage(UserOutboxEntity entity) {
        return UserOutboxMessage.builder()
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
