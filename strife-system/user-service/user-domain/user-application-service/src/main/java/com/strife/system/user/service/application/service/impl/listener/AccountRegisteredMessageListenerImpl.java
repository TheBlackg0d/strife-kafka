package com.strife.system.user.service.application.service.impl.listener;

import org.springframework.stereotype.Component;
import com.strife.system.user.service.application.service.dto.event.AccountRegisteredMessage;
import com.strife.system.user.service.application.service.handler.command.ProfileCommandHandler;
import com.strife.system.user.service.application.service.ports.inputs.message.listener.AccountRegisteredMessageListener;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class AccountRegisteredMessageListenerImpl implements AccountRegisteredMessageListener {

    private final ProfileCommandHandler profileCommandHandler;

    @Override
    public void accountRegistered(AccountRegisteredMessage message) {
        profileCommandHandler.createProfile(message);
    }

}
