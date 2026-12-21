package com.strife.system.messaging.service.application.service.dto.response.message;

import java.util.UUID;
import java.time.Instant;

import java.util.List;
import com.strife.system.messaging.service.application.service.dto.response.reaction.ReactionResponse;

import com.strife.system.messaging.service.application.service.dto.response.user.UserResponse;

import lombok.Builder;

@Builder
public record MessageResponse(UUID id, UUID channelId, String content, List<MessageMediaAttachment> media,
                UserResponse user, List<ReactionResponse> reactions, Instant createdAt, Instant updatedAt) {

}
