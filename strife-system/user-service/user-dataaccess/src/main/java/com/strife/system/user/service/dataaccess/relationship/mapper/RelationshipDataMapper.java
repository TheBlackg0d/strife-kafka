package com.strife.system.user.service.dataaccess.relationship.mapper;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.user.service.dataaccess.profile.entity.ProfileEntity;
import com.strife.system.user.service.dataaccess.relationship.entity.RelationshipEntity;
import com.strife.system.user.service.domain.core.entity.Relationship;
import com.strife.system.user.service.domain.core.valueobject.RelationshipId;

import java.util.UUID;
import java.util.function.Function;

import org.springframework.stereotype.Component;

@Component
public class RelationshipDataMapper {

    public Relationship relationshipEntityToRelationship(RelationshipEntity relationshipEntity) {
        return Relationship.builder()
                .relationshipId(new RelationshipId(relationshipEntity.getId()))
                .receiver(profileEntityToUserId(relationshipEntity.getReceiver()))
                .requestor(profileEntityToUserId(relationshipEntity.getRequester()))
                .statusInitiator(profileEntityToUserId(relationshipEntity.getStatusInitiator()))
                .relationshipStatus(relationshipEntity.getRelationshipStatus())
                .build();
    }

    public void copyToRelationshipEntity(Relationship relationship, RelationshipEntity entity,
            Function<UUID, ProfileEntity> profileReference) {
        entity.setRelationshipStatus(relationship.getRelationshipStatus());
        entity.setRequester(toProfileReference(relationship.getRequestor(), profileReference));
        entity.setReceiver(toProfileReference(relationship.getReceiver(), profileReference));
        entity.setStatusInitiator(toProfileReference(relationship.getStatusInitiator(), profileReference));
    }

    private UserId profileEntityToUserId(ProfileEntity profileEntity) {
        if (profileEntity == null) {
            return null;
        }
        return new UserId(profileEntity.getId());
    }

    private ProfileEntity toProfileReference(UserId userId, Function<UUID, ProfileEntity> profileReference) {
        if (userId == null) {
            return null;
        }
        return profileReference.apply(userId.getValue());
    }

}
