package com.strife.system.user.service.application.Rest;

import org.springframework.web.bind.annotation.RestController;

import com.strife.system.security.jwt.JwtPrincipal;
import com.strife.system.user.service.application.service.dto.commands.relationship.ChangeRelationshipStatusCommand;
import com.strife.system.user.service.application.service.dto.commands.relationship.SendFriendRequestCommand;
import com.strife.system.user.service.application.service.dto.response.relationship.RelationshipResponse;
import com.strife.system.user.service.application.service.ports.inputs.service.RelationshipApplicationService;

import org.springframework.web.bind.annotation.RequestMapping;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/api/relationships")
public class RelationshipController {

    private final RelationshipApplicationService relationshipApplicationService;

    public RelationshipController(RelationshipApplicationService relationshipApplicationService) {
        this.relationshipApplicationService = relationshipApplicationService;
    }

    @PostMapping("/{username}")
    public ResponseEntity<RelationshipResponse> sendFriendRequResponse(@PathVariable String username,
            @AuthenticationPrincipal JwtPrincipal principal) {

        SendFriendRequestCommand command = new SendFriendRequestCommand(principal.id(), username);
        RelationshipResponse response = relationshipApplicationService.sendFriendRequest(command);
        ResponseEntity<RelationshipResponse> entity = ResponseEntity.ok(response);

        return entity;
    }

    @PostMapping("/accept/{userId}")
    public ResponseEntity<RelationshipResponse> acceptFriendRequest(@PathVariable UUID userId,
            @AuthenticationPrincipal JwtPrincipal principal) {

        ChangeRelationshipStatusCommand command = new ChangeRelationshipStatusCommand(principal.id(), userId);
        RelationshipResponse response = relationshipApplicationService.acceptFriendRequest(command);
        ResponseEntity<RelationshipResponse> entity = ResponseEntity.ok(response);

        return entity;
    }

    @PostMapping("/reject/{userId}")
    public ResponseEntity<RelationshipResponse> rejectFriendRequest(@PathVariable UUID userId,
            @AuthenticationPrincipal JwtPrincipal principal) {

        ChangeRelationshipStatusCommand command = new ChangeRelationshipStatusCommand(principal.id(), userId);
        RelationshipResponse response = relationshipApplicationService.rejectFriendRequest(command);
        ResponseEntity<RelationshipResponse> entity = ResponseEntity.ok(response);

        return entity;
    }

    @PostMapping("/block/{userId}")
    public ResponseEntity<RelationshipResponse> blockUser(@PathVariable UUID userId,
            @AuthenticationPrincipal JwtPrincipal principal) {

        ChangeRelationshipStatusCommand command = new ChangeRelationshipStatusCommand(principal.id(), userId);
        RelationshipResponse response = relationshipApplicationService.blockUser(command);
        ResponseEntity<RelationshipResponse> entity = ResponseEntity.ok(response);

        return entity;
    }

    @PostMapping("/unblock/{userId}")
    public ResponseEntity<RelationshipResponse> unblockUser(@PathVariable UUID userId,
            @AuthenticationPrincipal JwtPrincipal principal) {

        ChangeRelationshipStatusCommand command = new ChangeRelationshipStatusCommand(principal.id(), userId);
        RelationshipResponse response = relationshipApplicationService.unblockUser(command);
        ResponseEntity<RelationshipResponse> entity = ResponseEntity.ok(response);

        return entity;
    }

}
