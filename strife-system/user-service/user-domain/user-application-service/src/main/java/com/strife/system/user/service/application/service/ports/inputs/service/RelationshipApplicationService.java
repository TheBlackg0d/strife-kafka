package com.strife.system.user.service.application.service.ports.inputs.service;

import jakarta.validation.Valid;
import com.strife.system.user.service.application.service.dto.commands.relationship.SendFriendRequestCommand;
import com.strife.system.user.service.application.service.dto.commands.relationship.ChangeRelationshipStatusCommand;
import com.strife.system.user.service.application.service.dto.commands.relationship.GetFriendQuery;
import com.strife.system.user.service.application.service.dto.response.relationship.FriendByStatusListResponse;

import com.strife.system.user.service.application.service.dto.response.relationship.RelationshipResponse;

public interface RelationshipApplicationService {

    FriendByStatusListResponse getFriends(@Valid GetFriendQuery query);

    RelationshipResponse sendFriendRequest(@Valid SendFriendRequestCommand command);

    RelationshipResponse acceptFriendRequest(@Valid ChangeRelationshipStatusCommand command);

    RelationshipResponse rejectFriendRequest(@Valid ChangeRelationshipStatusCommand command);

    RelationshipResponse unfriend(@Valid ChangeRelationshipStatusCommand command);

    RelationshipResponse blockUser(@Valid ChangeRelationshipStatusCommand command);

    RelationshipResponse unblockUser(@Valid ChangeRelationshipStatusCommand command);

}
