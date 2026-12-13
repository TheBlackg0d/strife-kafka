package com.strife.system.messaging.service.domain.core;

import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.domain.core.event.message.MessagePostedEvent;
import com.strife.system.messaging.service.domain.core.event.reaction.ReactionAddedEvent;
import com.strife.system.messaging.service.domain.core.event.reaction.ReactionRemovedEvent;
import com.strife.system.messaging.service.domain.core.valueobject.MessageContent;
import com.strife.system.messaging.service.domain.core.valueobject.Reaction;
import com.strife.system.messaging.service.domain.core.event.message.MessageDeletedEvent;
import com.strife.system.messaging.service.domain.core.event.message.MessageEditedEvent;

import com.strife.system.messaging.service.domain.core.entity.Channel;
import com.strife.system.messaging.service.domain.core.entity.Message;

public interface MessageDomainService {

    MessagePostedEvent postMessage(Channel channel, UserId sender, Message message);

    MessageEditedEvent editMessage(UserId by, Channel channel, Message message, MessageContent newContent);

    MessageDeletedEvent deleteMessage(UserId by, Channel channel, Message message);

    ReactionAddedEvent addReaction(UserId by, Channel channel, Message message, Reaction reaction);

    ReactionRemovedEvent removeReaction(UserId by, Channel channel, Message message, Reaction reaction);

}
