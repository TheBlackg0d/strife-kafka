package com.strife.system.messaging.service.application.service.port.input.message;

import com.strife.system.messaging.service.application.service.dto.event.RelationshipChangedMessage;

public interface RelationshipChangedMessageListener {

    void relationshipChanged(RelationshipChangedMessage message);
}
