package com.strife.system.user.service.domain.core.valueobject;

import java.util.UUID;

import com.strife.system.domain.valueobject.BaseId;

public class RelationshipId extends BaseId<UUID> {

    protected RelationshipId(UUID value) {
        super(value);
    }

}
