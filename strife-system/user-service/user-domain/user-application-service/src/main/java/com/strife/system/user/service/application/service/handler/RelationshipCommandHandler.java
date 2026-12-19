package com.strife.system.user.service.application.service.handler;

import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.user.service.application.service.dto.commands.relationship.SendFriendRequestCommand;
import com.strife.system.domain.valueobject.UserId;
import com.strife.system.user.service.application.service.dto.commands.relationship.ChangeRelationshipStatusCommand;
import com.strife.system.user.service.application.service.dto.response.relationship.FriendResponse;
import com.strife.system.user.service.application.service.dto.response.relationship.RelationshipResponse;
import com.strife.system.user.service.application.service.helper.RelationshipApplicationHelper;
import com.strife.system.user.service.application.service.mapper.ProfileDataMapper;
import com.strife.system.user.service.application.service.ports.outputs.repository.ProfileRepository;
import com.strife.system.user.service.application.service.ports.outputs.repository.RelationshipRepository;
import com.strife.system.user.service.domain.core.RelationshipDomainService;
import com.strife.system.user.service.domain.core.entity.Profile;
import com.strife.system.user.service.domain.core.entity.Relationship;
import com.strife.system.user.service.domain.core.event.relationship.RelationshipChangedEvent;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class RelationshipCommandHandler {

    private final ProfileRepository profileRepository;

    private final ProfileDataMapper profileDataMapper;

    private final RelationshipRepository relationshipRepository;

    private final RelationshipApplicationHelper relationshipApplicationHelper;

    private final RelationshipDomainService relationshipDomainService;

    @Transactional
    public RelationshipResponse handleSendFriendRequestCommand(SendFriendRequestCommand command) {

        Profile profile = profileRepository.findByUsername(command.username())
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        UserId requester = new UserId(command.requester());
        UserId receiver = new UserId(profile.getId().getValue());

        RelationshipChangedEvent relationshipChangedEvent = relationshipRepository
                .findBetweenUsers(command.requester(), profile.getId().getValue())
                .map(existing -> relationshipDomainService.resendFriendRequest(existing, requester, receiver))
                .orElseGet(() -> relationshipDomainService.sendFriendRequest(requester, receiver));

        Relationship relationship = relationshipChangedEvent.getRelationship();

        List<FriendResponse> friends = getFriends(command.requester(), profile.getId().getValue());

        relationshipApplicationHelper.persistRelationship(relationship, relationshipChangedEvent);

        return new RelationshipResponse(relationship.getRelationshipStatus(), friends.getFirst(), friends.getLast());
    }

    @Transactional
    public RelationshipResponse handleAcceptFriendRequestCommand(ChangeRelationshipStatusCommand command) {
        Relationship relationship = findRelationship(command.currentUserId(), command.userId());

        RelationshipChangedEvent relationshipChangedEvent = relationshipDomainService.acceptFriendRequest(relationship,
                new UserId(command.currentUserId()));

        List<FriendResponse> friends = getFriends(command.currentUserId(), command.userId());

        relationshipApplicationHelper.persistRelationship(relationship, relationshipChangedEvent);

        return new RelationshipResponse(relationship.getRelationshipStatus(), friends.getFirst(), friends.getLast());
    }

    @Transactional
    public RelationshipResponse handleRejectFriendRequestCommand(ChangeRelationshipStatusCommand command) {
        Relationship relationship = findRelationship(command.currentUserId(), command.userId());

        RelationshipChangedEvent relationshipChangedEvent = relationshipDomainService.denyFriendRequest(relationship,
                new UserId(command.currentUserId()));

        List<FriendResponse> friends = getFriends(command.currentUserId(), command.userId());

        relationshipApplicationHelper.persistRelationship(relationship, relationshipChangedEvent);

        return new RelationshipResponse(relationship.getRelationshipStatus(), friends.getFirst(), friends.getLast());
    }

    @Transactional
    public RelationshipResponse handleUnfriendCommand(ChangeRelationshipStatusCommand command) {
        Relationship relationship = findRelationship(command.currentUserId(), command.userId());

        RelationshipChangedEvent relationshipChangedEvent = relationshipDomainService.removeFriend(relationship,
                new UserId(command.currentUserId()));

        List<FriendResponse> friends = getFriends(command.currentUserId(), command.userId());

        relationshipApplicationHelper.persistRelationship(relationship, relationshipChangedEvent);

        return new RelationshipResponse(relationship.getRelationshipStatus(), friends.getFirst(), friends.getLast());
    }

    @Transactional
    public RelationshipResponse handleBlockUserCommand(ChangeRelationshipStatusCommand command) {
        Relationship relationship = findRelationship(command.currentUserId(), command.userId());

        RelationshipChangedEvent relationshipChangedEvent = relationshipDomainService.blockUser(relationship,
                new UserId(command.currentUserId()));

        List<FriendResponse> friends = getFriends(command.currentUserId(), command.userId());

        relationshipApplicationHelper.persistRelationship(relationship, relationshipChangedEvent);

        return new RelationshipResponse(relationship.getRelationshipStatus(), friends.getFirst(), friends.getLast());
    }

    @Transactional
    public RelationshipResponse handleUnblockUserCommand(ChangeRelationshipStatusCommand command) {
        Relationship relationship = findRelationship(command.currentUserId(), command.userId());

        RelationshipChangedEvent relationshipChangedEvent = relationshipDomainService.unblockUser(relationship,
                new UserId(command.currentUserId()));

        List<FriendResponse> friends = getFriends(command.currentUserId(), command.userId());

        relationshipApplicationHelper.persistRelationship(relationship, relationshipChangedEvent);

        return new RelationshipResponse(relationship.getRelationshipStatus(), friends.getFirst(), friends.getLast());
    }

    private Relationship findRelationship(UUID currentUserId, UUID userId) {
        return relationshipRepository.findBetweenUsers(currentUserId, userId)
                .orElseThrow(() -> new RuntimeException("Relationship not found"));
    }

    private List<FriendResponse> getFriends(UUID currentUserId, UUID userId) {
        List<FriendResponse> friends = profileRepository.findAllById(Set.of(currentUserId, userId))
                .stream()
                .map(profileDataMapper::profileToFriendResponse)
                .toList();

        if (friends.size() != 2) {
            throw new RuntimeException("One or both profiles not found");
        }
        return friends;
    }

}
