package com.strife.system.user.service.dataaccess.relationship.mapper;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.user.service.dataaccess.profile.entity.ProfileEntity;
import com.strife.system.user.service.dataaccess.relationship.entity.RelationshipEntity;
import com.strife.system.user.service.domain.core.entity.Relationship;
import com.strife.system.user.service.domain.core.valueobject.RelationshipId;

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

    public RelationshipEntity relationshipToRelationshipEntity(Relationship relationship) {
        if (relationship == null) {
            return null;
        }
        return RelationshipEntity.builder()
                .id(relationship.getId().getValue())
                .relationshipStatus(relationship.getRelationshipStatus())
                .requester(userIdToProfileEntity(relationship.getRequestor()))
                .receiver(userIdToProfileEntity(relationship.getReceiver()))
                .statusInitiator(userIdToProfileEntity(relationship.getStatusInitiator()))
                .build();
    }

    private UserId profileEntityToUserId(ProfileEntity profileEntity) {
        if (profileEntity == null) {
            return null;
        }
        return new UserId(profileEntity.getId());
    }

    private ProfileEntity userIdToProfileEntity(UserId userId) {
        if (userId == null) {
            return null;
        }
        return ProfileEntity.builder().id(userId.getValue()).build();
    }

}
