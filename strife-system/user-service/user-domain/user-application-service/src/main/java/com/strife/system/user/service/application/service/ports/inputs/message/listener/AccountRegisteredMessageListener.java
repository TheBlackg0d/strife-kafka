package com.strife.system.user.service.application.service.ports.inputs.message.listener;

import com.strife.system.user.service.application.service.dto.event.AccountRegisteredMessage;

public interface AccountRegisteredMessageListener {

    void accountRegistered(AccountRegisteredMessage message);
}
