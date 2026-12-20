package com.strife.system.messaging.service.dataaccess.reaction.adapter;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.strife.system.messaging.service.application.service.port.output.repository.reaction.ReactionRepository;
import com.strife.system.messaging.service.dataaccess.reaction.entity.ReactionEntity;
import com.strife.system.messaging.service.dataaccess.reaction.mapper.ReactionDataAccessMapper;
import com.strife.system.messaging.service.dataaccess.reaction.repository.ReactionJpaRepository;
import com.strife.system.messaging.service.domain.core.valueobject.Reaction;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class ReactionRepositoryImpl implements ReactionRepository {

    private final ReactionDataAccessMapper reactionMapper;
    private final ReactionJpaRepository reactionJpaRepository;

    @Override
    public List<Reaction> findAllByMessageId(UUID messageId) {
        return reactionJpaRepository.findAllByMessageId(messageId)
                .stream()
                .map(reactionMapper::toReactionDomain)
                .toList();
    }

    @Override
    public Reaction saveReaction(UUID messageId, Reaction reaction) {
        ReactionEntity reactionEntity = reactionMapper.toReactionEntity(messageId, reaction);

        ReactionEntity savedEntity = reactionJpaRepository.save(reactionEntity);
        return reactionMapper.toReactionDomain(savedEntity);
    }

    @Override
    public void removeReaction(UUID messageId, Reaction reaction) {
        reactionJpaRepository.deleteReaction(messageId,
                reaction.getUserId().getValue(),
                reaction.getEmoji());
    }

}
