package com.strife.system.messaging.service.domain.core.entity;

import com.strife.system.domain.entity.AggregateRoot;
import com.strife.system.domain.valueobject.UserId;
import java.time.Instant;
import com.strife.system.messaging.service.domain.core.exception.MessageDomainException;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelId;
import com.strife.system.messaging.service.domain.core.valueobject.MessageContent;
import com.strife.system.messaging.service.domain.core.valueobject.MessageMedia;
import com.strife.system.messaging.service.domain.core.valueobject.MessagingId;
import com.strife.system.messaging.service.domain.core.valueobject.Reaction;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public class Message extends AggregateRoot<MessagingId> {

    private UserId senderId;

    private ChannelId channelId;

    private MessageContent content;

    private List<MessageMedia> media;

    private Set<Reaction> reactions;

    private Instant createdAt;

    private Instant updatedAt;

    public void initializeMessage() {
        setId(new MessagingId(UUID.randomUUID()));
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    public void validateMessage() {

        if (getId() != null) {
            throw new MessageDomainException("Message is not correct state for initialization");
        }

        if (content == null) {
            throw new MessageDomainException("Message content cannot be null");
        }

        content.isValidContent();
    }

    public void edit(UserId userId, MessageContent newContent) {
        if (newContent == null) {
            throw new MessageDomainException("New content cannot be null or empty");
        }

        if (!this.senderId.equals(userId)) {
            throw new MessageDomainException("Only the sender can update the message content");
        }

        this.content = newContent;
        this.updatedAt = Instant.now();
    }

    public void checkCanDelete(UserId requesterId) {
        if (!this.senderId.equals(requesterId)) {
            throw new MessageDomainException("Only the sender can delete the message");
        }
    }

    public void removeMedia(UserId requesterId, MessageMedia mediaToRemove) {
        if (!this.senderId.equals(requesterId)) {
            throw new MessageDomainException("Only the sender can remove media from the message");
        }

        this.media.remove(mediaToRemove);
    }

    public void removeReaction(UserId by, Reaction reaction) {
        if (!reactions.contains(reaction)) {
            throw new MessageDomainException("Reaction not found");
        }

        if (!reaction.getUserId().equals(by)) {
            throw new MessageDomainException("Only the user who added the reaction can remove it");
        }

        reactions.remove(reaction);
    }

    public void addReaction(UserId by, Reaction reaction) {
        if (reactions.contains(reaction)) {
            throw new MessageDomainException("Reaction already exists");
        }

        if (!reaction.getUserId().equals(by)) {
            throw new MessageDomainException("Only the user who added the reaction can add it");
        }

        reactions.add(reaction);
    }

    private Message(Builder builder) {
        super.setId(builder.messagingId);
        this.senderId = builder.senderId;
        this.channelId = builder.channelId;
        this.content = builder.content;
        this.media = builder.media;
        this.reactions = builder.reactions;
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private MessagingId messagingId;
        private UserId senderId;
        private ChannelId channelId;
        private MessageContent content;
        private List<MessageMedia> media;
        private Set<Reaction> reactions;
        private Instant updatedAt;
        private Instant createdAt;

        private Builder() {
        }

        public Builder messagingId(MessagingId messagingId) {
            this.messagingId = messagingId;
            return this;
        }

        public Builder senderId(UserId senderId) {
            this.senderId = senderId;
            return this;
        }

        public Builder channelId(ChannelId channelId) {
            this.channelId = channelId;
            return this;
        }

        public Builder content(MessageContent content) {
            this.content = content;
            return this;
        }

        public Builder media(List<MessageMedia> media) {
            this.media = media;
            return this;
        }

        public Builder reactions(Set<Reaction> reactions) {
            this.reactions = reactions;
            return this;
        }

        public Builder createdAt(Instant createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder updatedAt(Instant updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public Message build() {
            return new Message(this);
        }
    }

    public UserId getSenderId() {
        return senderId;
    }

    public ChannelId getChannelId() {
        return channelId;
    }

    public MessageContent getContent() {
        return content;
    }

    public List<MessageMedia> getMedia() {
        return media;
    }

    public Set<Reaction> getReactions() {
        return reactions;
    }
}
