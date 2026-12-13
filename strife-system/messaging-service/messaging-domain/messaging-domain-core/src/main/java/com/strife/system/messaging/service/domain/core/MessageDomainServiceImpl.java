package com.strife.system.messaging.service.domain.core;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import com.strife.system.domain.constant.DomainConstants;
import com.strife.system.messaging.service.domain.core.valueobject.MessageContent;
import com.strife.system.messaging.service.domain.core.entity.Channel;
import com.strife.system.messaging.service.domain.core.entity.Message;
import com.strife.system.messaging.service.domain.core.event.message.MessagePostedEvent;
import com.strife.system.messaging.service.domain.core.event.message.MessageDeletedEvent;
import com.strife.system.messaging.service.domain.core.event.message.MessageEditedEvent;
import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.domain.core.event.reaction.ReactionAddedEvent;
import com.strife.system.messaging.service.domain.core.event.reaction.ReactionRemovedEvent;
import com.strife.system.messaging.service.domain.core.valueobject.Reaction;

public class MessageDomainServiceImpl implements MessageDomainService {

    @Override
    public MessagePostedEvent postMessage(Channel channel, UserId sender, Message message) {
        channel.checkPostMessage(sender);
        channel.messageBelongsToChannel(message);
        message.validateMessage();
        message.initializeMessage();
        return new MessagePostedEvent(message, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));

    }

    @Override
    public MessageEditedEvent editMessage(UserId by, Channel channel, Message message, MessageContent newContent) {
        channel.checkPostMessage(by);
        channel.messageBelongsToChannel(message);
        message.edit(by, newContent);
        return new MessageEditedEvent(message, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

    @Override
    public MessageDeletedEvent deleteMessage(UserId by, Channel channel, Message message) {
        channel.checkPostMessage(by);
        channel.messageBelongsToChannel(message);
        message.checkCanDelete(by);
        return new MessageDeletedEvent(message, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

    @Override
    public ReactionAddedEvent addReaction(UserId by, Channel channel, Message message, Reaction reaction) {
        channel.checkPostMessage(by);
        channel.messageBelongsToChannel(message);
        message.addReaction(by, reaction);
        return new ReactionAddedEvent(message.getId(), reaction, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

    @Override
    public ReactionRemovedEvent removeReaction(UserId by, Channel channel, Message message, Reaction reaction) {
        channel.checkPostMessage(by);
        channel.messageBelongsToChannel(message);
        message.removeReaction(by, reaction);
        return new ReactionRemovedEvent(message.getId(), reaction, ZonedDateTime.now(ZoneId.of(DomainConstants.UTC)));
    }

}
