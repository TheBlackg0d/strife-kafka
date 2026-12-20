package com.strife.system.user.service.application.service.helper;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.outbox.helper.OutboxHelper;
import com.strife.system.user.service.application.service.outbox.model.RelationshipChangedEventPayload;
import com.strife.system.user.service.application.service.ports.outputs.repository.UserOutboxRepository;

import tools.jackson.databind.ObjectMapper;

@Component
public class UserOutboxHelper extends OutboxHelper {
    public static final String RELATIONSHIP_CHANGED_EVENT_TYPE = "RelationshipChanged";

    public UserOutboxHelper(UserOutboxRepository userOutboxRepository, ObjectMapper objectMapper) {
        super(userOutboxRepository, objectMapper);
    }

    @Transactional
    public void saveRelationshipChangedOutboxMessage(RelationshipChangedEventPayload payload) {
        saveOutboxMessage(payload.relationshipId(), RELATIONSHIP_CHANGED_EVENT_TYPE, payload);
    }
}
