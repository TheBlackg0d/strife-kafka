package com.strife.system.auth.service.domain.core.valueobject;

import java.util.UUID;

import com.strife.system.domain.valueobject.BaseId;

public class AccountId extends BaseId<UUID> {

    protected AccountId(UUID value) {
        super(value);
    }

}
