package com.strife.system.messaging.service.dataaccess.reaction.mapper;

import org.springframework.stereotype.Component;

import com.strife.system.common.user.dataaccess.entity.UserEntity;
import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.dataaccess.reaction.entity.ReactionEntity;
import com.strife.system.messaging.service.domain.core.valueobject.Reaction;

@Component
public class ReactionDataAccessMapper {

    public Reaction toReactionDomain(ReactionEntity reactionEntity) {
        return new Reaction(new UserId(reactionEntity.getUser().getId()),
                reactionEntity.getEmoji());
    }

    public ReactionEntity toReactionEntity(Reaction reaction) {
        return ReactionEntity.builder()
                .user(UserEntity.builder().id(reaction.getUserId().getValue()).build())
                .emoji(reaction.getEmoji())
                .build();
    }
}
