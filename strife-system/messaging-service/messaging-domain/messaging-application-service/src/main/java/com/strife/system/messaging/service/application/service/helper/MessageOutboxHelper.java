package com.strife.system.messaging.service.application.service.helper;

import java.util.Set;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.strife.system.messaging.service.application.service.outbox.model.MessageEventPayload;
import com.strife.system.messaging.service.application.service.port.output.repository.outbox.MessageOutboxRepository;
import com.strife.system.outbox.helper.OutboxHelper;

import tools.jackson.databind.ObjectMapper;

@Component
public class MessageOutboxHelper extends OutboxHelper {

    public static final String MESSAGE_POSTED_TYPE = "MessagePosted";

    public static final String MESSAGE_DELETED_TYPE = "MessageDeleted";

    public static final String MESSAGE_EDITED_TYPE = "MessageEdited";

    /** Every type this helper saves; the cleaner deletes COMPLETED rows of these. */
    public static final Set<String> MESSAGE_EVENT_TYPES = Set.of(MESSAGE_POSTED_TYPE, MESSAGE_EDITED_TYPE,
            MESSAGE_DELETED_TYPE);

    public MessageOutboxHelper(MessageOutboxRepository messageOutboxRepository, ObjectMapper objectMapper) {
        super(messageOutboxRepository, objectMapper);
    }

    @Transactional
    public void saveMessagePostedOutboxMessage(MessageEventPayload payload) {
        this.saveOutboxMessage(payload.messageId(), MESSAGE_POSTED_TYPE, payload);
    }

    @Transactional
    public void saveMessageEditedOutboxMessage(MessageEventPayload payload) {
        this.saveOutboxMessage(payload.messageId(), MESSAGE_EDITED_TYPE, payload);
    }

    @Transactional
    public void saveMessageDeletedOutboxMessage(MessageEventPayload payload) {
        this.saveOutboxMessage(payload.messageId(), MESSAGE_DELETED_TYPE, payload);
    }
}
