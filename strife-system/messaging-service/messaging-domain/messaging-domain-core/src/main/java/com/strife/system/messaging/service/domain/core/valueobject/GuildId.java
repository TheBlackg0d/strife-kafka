package com.strife.system.messaging.service.domain.core.valueobject;

import java.util.UUID;
import com.strife.system.domain.valueobject.BaseId;

public class GuildId extends BaseId<UUID> {

    public GuildId(UUID value) {
        super(value);
    }
}
