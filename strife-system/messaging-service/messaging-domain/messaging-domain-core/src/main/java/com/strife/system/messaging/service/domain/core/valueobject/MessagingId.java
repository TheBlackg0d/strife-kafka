package com.strife.system.messaging.service.domain.core.valueobject;

import java.util.UUID;

import com.strife.system.domain.valueobject.BaseId;

public class MessagingId extends BaseId<UUID> {

    public MessagingId(UUID value) {
        super(value);
    }

}
