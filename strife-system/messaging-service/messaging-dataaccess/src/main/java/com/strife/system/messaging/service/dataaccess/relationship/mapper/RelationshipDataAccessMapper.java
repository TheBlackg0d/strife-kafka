package com.strife.system.messaging.service.dataaccess.relationship.mapper;

import org.springframework.stereotype.Component;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.dataaccess.relationship.entity.RelationshipEntity;
import com.strife.system.messaging.service.domain.core.valueobject.Relationship;

@Component
public class RelationshipDataAccessMapper {

    public Relationship toRelationshipDomain(RelationshipEntity relationshipEntity) {
        return new Relationship(new UserId(relationshipEntity.getUserId()),
                new UserId(relationshipEntity.getOtherUserId()),
                relationshipEntity.getStatus());
    }
}
