package com.strife.system.messaging.service.dataaccess.reaction.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.strife.system.common.user.dataaccess.entity.UserEntity;
import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.dataaccess.message.entity.MessageEntity;
import com.strife.system.messaging.service.dataaccess.reaction.entity.ReactionEntity;
import com.strife.system.messaging.service.domain.core.valueobject.Reaction;

@Component
public class ReactionDataAccessMapper {

    public Reaction toReactionDomain(ReactionEntity reactionEntity) {
        return new Reaction(new UserId(reactionEntity.getUser().getId()),
                reactionEntity.getEmoji());
    }

    public ReactionEntity toReactionEntity(UUID messageId, Reaction reaction) {
        return ReactionEntity.builder()
                .user(UserEntity.builder().id(reaction.getUserId().getValue()).build())
                .message(MessageEntity.builder().id(messageId).build())
                .emoji(reaction.getEmoji())
                .build();
    }
}
