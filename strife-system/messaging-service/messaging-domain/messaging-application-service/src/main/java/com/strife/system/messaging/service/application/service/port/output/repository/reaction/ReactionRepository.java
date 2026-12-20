package com.strife.system.messaging.service.application.service.port.output.repository.reaction;

import com.strife.system.messaging.service.domain.core.valueobject.Reaction;
import java.util.List;
import java.util.UUID;

public interface ReactionRepository {

    List<Reaction> findAllByMessageId(UUID messageId);

    Reaction saveReaction(UUID messageId, Reaction reaction);

    void removeReaction(UUID messageId, Reaction reaction);
}
