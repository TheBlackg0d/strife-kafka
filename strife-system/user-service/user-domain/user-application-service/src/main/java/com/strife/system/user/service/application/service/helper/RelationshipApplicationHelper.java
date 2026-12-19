package com.strife.system.user.service.application.service.helper;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.user.service.application.service.mapper.RelationshipDataMapper;
import com.strife.system.user.service.application.service.outbox.model.RelationshipChangedEventPayload;
import com.strife.system.user.service.application.service.ports.outputs.repository.RelationshipRepository;
import com.strife.system.user.service.domain.core.entity.Relationship;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipChangedEvent;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class RelationshipApplicationHelper {

    private final RelationshipRepository relationshipRepository;

    private final UserOutboxHelper userOutboxHelper;

    private final RelationshipDataMapper relationshipDataMapper;

    @Transactional
    public void persistRelationship(Relationship relationship, RelationshipChangedEvent relationshipChangedEvent) {
        relationshipRepository.save(relationship);

        RelationshipChangedEventPayload relationshipChangedEventPayload = relationshipDataMapper
                .toRelationshipChangedEventPayload(relationshipChangedEvent);

        userOutboxHelper.saveRelationshipChangedOutboxMessage(relationshipChangedEventPayload);

    }
}
