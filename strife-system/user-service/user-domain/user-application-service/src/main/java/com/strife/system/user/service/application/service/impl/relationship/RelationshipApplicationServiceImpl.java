package com.strife.system.user.service.application.service.impl.relationship;

import com.strife.system.user.service.application.service.dto.commands.relationship.SendFriendRequestCommand;

import org.springframework.stereotype.Service;

import com.strife.system.user.service.application.service.dto.commands.relationship.ChangeRelationshipStatusCommand;
import com.strife.system.user.service.application.service.dto.commands.relationship.GetFriendQuery;
import com.strife.system.user.service.application.service.dto.response.relationship.FriendByStatusListResponse;

import com.strife.system.user.service.application.service.dto.response.relationship.RelationshipResponse;
import com.strife.system.user.service.application.service.handler.RelationshipCommandHandler;
import com.strife.system.user.service.application.service.handler.RelationshipQueryHandler;
import com.strife.system.user.service.application.service.ports.inputs.service.RelationshipApplicationService;

import jakarta.validation.Valid;

@Service
public class RelationshipApplicationServiceImpl implements RelationshipApplicationService {

    private final RelationshipCommandHandler relationshipCommandHandler;

    private final RelationshipQueryHandler relationshipQueryHandler;

    public RelationshipApplicationServiceImpl(RelationshipCommandHandler relationshipCommandHandler,
            RelationshipQueryHandler relationshipQueryHandler) {
        this.relationshipCommandHandler = relationshipCommandHandler;
        this.relationshipQueryHandler = relationshipQueryHandler;
    }

    @Override
    public FriendByStatusListResponse getFriends(@Valid GetFriendQuery query) {
        return relationshipQueryHandler.getFriendByStatusList(query);
    }

    @Override
    public RelationshipResponse sendFriendRequest(@Valid SendFriendRequestCommand command) {
        return relationshipCommandHandler.handleSendFriendRequestCommand(command);
    }

    @Override
    public RelationshipResponse acceptFriendRequest(@Valid ChangeRelationshipStatusCommand command) {
        return relationshipCommandHandler.handleAcceptFriendRequestCommand(command);
    }

    @Override
    public RelationshipResponse rejectFriendRequest(@Valid ChangeRelationshipStatusCommand command) {
        return relationshipCommandHandler.handleRejectFriendRequestCommand(command);
    }

    @Override
    public RelationshipResponse unfriend(@Valid ChangeRelationshipStatusCommand command) {
        return relationshipCommandHandler.handleUnfriendCommand(command);
    }

    @Override
    public RelationshipResponse blockUser(@Valid ChangeRelationshipStatusCommand command) {
        return relationshipCommandHandler.handleBlockUserCommand(command);
    }

    @Override
    public RelationshipResponse unblockUser(@Valid ChangeRelationshipStatusCommand command) {
        return relationshipCommandHandler.handleUnblockUserCommand(command);
    }

}