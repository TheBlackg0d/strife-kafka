package com.strife.system.user.service.application.service.handler;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.Map;

import com.strife.system.user.service.application.service.ports.outputs.repository.ProfileRepository;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.user.service.domain.core.entity.Profile;
import com.strife.system.user.service.application.service.dto.commands.relationship.GetFriendQuery;
import com.strife.system.user.service.application.service.dto.response.relationship.FriendByStatusListResponse;
import com.strife.system.user.service.application.service.dto.response.relationship.FriendResponse;
import com.strife.system.user.service.application.service.mapper.ProfileDataMapper;
import com.strife.system.user.service.application.service.ports.outputs.repository.RelationshipRepository;
import com.strife.system.user.service.domain.core.entity.Relationship;

public class RelationshipQueryHandler {

    private final RelationshipRepository relationshipRepository;

    private final ProfileDataMapper profileDataMapper;

    private final ProfileRepository profileRepository;

    public RelationshipQueryHandler(RelationshipRepository relationshipRepository,
            ProfileDataMapper profileDataMapper,
            ProfileRepository profileRepository) {
        this.relationshipRepository = relationshipRepository;

        this.profileDataMapper = profileDataMapper;
        this.profileRepository = profileRepository;
    }

    public FriendByStatusListResponse getFriendByStatusList(GetFriendQuery query) {
        List<Relationship> relationships = relationshipRepository
                .findAllByUserId(query.userId());

        Map<UserId, FriendResponse> friendProfiles = getRelationshipProfiles(relationships, new UserId(query.userId()));

        FriendByStatusListResponse result = new FriendByStatusListResponse();

        result.addFriendInAllStatus(
                getFriends(relationships, new UserId(query.userId())).stream()
                        .map(friendProfiles::get)
                        .toList());

        result.addFriendInBlockedStatus(
                getBlockedRelationshipList(relationships, new UserId(query.userId())).stream()
                        .map(friendProfiles::get)
                        .toList());

        result.addFriendInReceivedStatus(
                getFriendRequestReceived(relationships, new UserId(query.userId())).stream()
                        .map(friendProfiles::get)
                        .toList());

        result.addFriendInSentStatus(
                getFriendRequestSent(relationships, new UserId(query.userId())).stream()
                        .map(friendProfiles::get)
                        .toList());

        return result;
    }

    private Map<UserId, FriendResponse> getRelationshipProfiles(List<Relationship> relationships, UserId userId) {
        Set<UUID> profileIds = relationships.stream()
                .map(r -> r.getOtherUserId(userId).getValue())
                .collect(Collectors.toSet());

        List<Profile> profiles = profileRepository.findAllById(profileIds);

        return profiles.stream()
                .collect(Collectors.toMap(profile -> new UserId(profile.getId().getValue()),
                        profileDataMapper::profileToFriendResponse));
    }

    private List<UserId> getFriends(List<Relationship> relationships, UserId userId) {
        return relationships.stream()
                .filter(r -> r.isFriend(userId))
                .map(r -> r.getOtherUserId(userId))
                .toList();

    }

    private List<UserId> getBlockedRelationshipList(List<Relationship> relationships, UserId userId) {
        return relationships.stream()
                .filter(r -> r.isBlocked(userId))
                .map(r -> r.getOtherUserId(userId))
                .toList();
    }

    private List<UserId> getFriendRequestReceived(List<Relationship> relationships, UserId userId) {
        return relationships.stream()
                .filter(r -> r.isPendingRequestApproval(userId))
                .map(r -> r.getOtherUserId(userId))
                .toList();
    }

    private List<UserId> getFriendRequestSent(List<Relationship> relationships, UserId userId) {
        return relationships.stream()
                .filter(r -> r.isPendingRequestSent(userId))
                .map(r -> r.getOtherUserId(userId))
                .toList();
    }

}
