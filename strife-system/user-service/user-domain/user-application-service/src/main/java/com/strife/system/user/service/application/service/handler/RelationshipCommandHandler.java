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
import com.strife.system.user.service.application.service.mapper.ProfileDataMapper;
import com.strife.system.user.service.application.service.ports.outputs.repository.ProfileRepository;
import com.strife.system.user.service.application.service.ports.outputs.repository.RelationshipRepository;
import com.strife.system.user.service.domain.core.RelationshipDomainService;
import com.strife.system.user.service.domain.core.entity.Profile;
import com.strife.system.user.service.domain.core.entity.Relationship;

@Component
public class RelationshipCommandHandler {

    private final ProfileRepository profileRepository;

    private final ProfileDataMapper profileDataMapper;

    private final RelationshipRepository relationshipRepository;

    private final RelationshipDomainService relationshipDomainService;

    public RelationshipCommandHandler(
            ProfileRepository profileRepository,
            ProfileDataMapper profileDataMapper,
            RelationshipRepository relationshipRepository,
            RelationshipDomainService relationshipDomainService) {
        this.profileRepository = profileRepository;
        this.profileDataMapper = profileDataMapper;
        this.relationshipRepository = relationshipRepository;
        this.relationshipDomainService = relationshipDomainService;
    }

    @Transactional
    public RelationshipResponse handleSendFriendRequestCommand(SendFriendRequestCommand command) {

        Profile profile = profileRepository.findByUsername(command.username())
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        Relationship relationship = relationshipRepository
                .findByReceiverIdAndSenderId(profile.getId().getValue(), command.requester())
                .orElseThrow(() -> new RuntimeException("Relationship not found"));

        relationshipDomainService.sendFriendRequest(relationship, new UserId(command.requester()),
                new UserId(profile.getId().getValue()));

        List<FriendResponse> friends = getFriends(command.requester(), profile.getId().getValue());

        relationshipRepository.save(relationship);

        return new RelationshipResponse(relationship.getRelationshipStatus(), friends.getFirst(), friends.getLast());
    }

    @Transactional
    public RelationshipResponse handleAcceptFriendRequestCommand(ChangeRelationshipStatusCommand command) {
        Relationship relationship = relationshipRepository
                .findByReceiverIdAndSenderId(command.currentUserId(), command.userId())
                .orElseThrow(() -> new RuntimeException("Relationship not found"));

        relationshipDomainService.acceptFriendRequest(relationship, new UserId(command.currentUserId()));

        List<FriendResponse> friends = getFriends(command.currentUserId(), command.userId());

        relationshipRepository.save(relationship);

        return new RelationshipResponse(relationship.getRelationshipStatus(), friends.getFirst(), friends.getLast());
    }

    @Transactional
    public RelationshipResponse handleRejectFriendRequestCommand(ChangeRelationshipStatusCommand command) {
        Relationship relationship = relationshipRepository
                .findByReceiverIdAndSenderId(command.currentUserId(), command.userId())
                .orElseThrow(() -> new RuntimeException("Relationship not found"));

        relationshipDomainService.denyFriendRequest(relationship, new UserId(command.currentUserId()));

        List<FriendResponse> friends = getFriends(command.currentUserId(), command.userId());

        relationshipRepository.save(relationship);

        return new RelationshipResponse(relationship.getRelationshipStatus(), friends.getFirst(), friends.getLast());
    }

    @Transactional
    public RelationshipResponse handleUnfriendCommand(ChangeRelationshipStatusCommand command) {
        Relationship relationship = relationshipRepository
                .findByReceiverIdAndSenderId(command.currentUserId(), command.userId())
                .orElseThrow(() -> new RuntimeException("Relationship not found"));

        relationshipDomainService.removeFriend(relationship, new UserId(command.currentUserId()));

        List<FriendResponse> friends = getFriends(command.currentUserId(), command.userId());

        relationshipRepository.save(relationship);

        return new RelationshipResponse(relationship.getRelationshipStatus(), friends.getFirst(), friends.getLast());
    }

    @Transactional
    public RelationshipResponse handleBlockUserCommand(ChangeRelationshipStatusCommand command) {
        Relationship relationship = relationshipRepository
                .findByReceiverIdAndSenderId(command.currentUserId(), command.userId())
                .orElseThrow(() -> new RuntimeException("Relationship not found"));

        relationshipDomainService.blockUser(relationship, new UserId(command.currentUserId()));

        List<FriendResponse> friends = getFriends(command.currentUserId(), command.userId());

        relationshipRepository.save(relationship);

        return new RelationshipResponse(relationship.getRelationshipStatus(), friends.getFirst(), friends.getLast());
    }

    @Transactional
    public RelationshipResponse handleUnblockUserCommand(ChangeRelationshipStatusCommand command) {
        Relationship relationship = relationshipRepository
                .findByReceiverIdAndSenderId(command.currentUserId(), command.userId())
                .orElseThrow(() -> new RuntimeException("Relationship not found"));

        relationshipDomainService.unblockUser(relationship, new UserId(command.currentUserId()));

        List<FriendResponse> friends = getFriends(command.currentUserId(), command.userId());

        relationshipRepository.save(relationship);

        return new RelationshipResponse(relationship.getRelationshipStatus(), friends.getFirst(), friends.getLast());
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
