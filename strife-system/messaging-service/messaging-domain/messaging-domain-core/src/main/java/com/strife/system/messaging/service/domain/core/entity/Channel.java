package com.strife.system.messaging.service.domain.core.entity;

import com.strife.system.domain.entity.AggregateRoot;
import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.domain.core.exception.ChannelDomainException;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import com.strife.system.messaging.service.domain.core.valueobject.ChannelId;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelMember;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelType;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelName;
import com.strife.system.messaging.service.domain.core.valueobject.DmKey;
import com.strife.system.messaging.service.domain.core.valueobject.GuildId;

public class Channel extends AggregateRoot<ChannelId> {

    private ChannelType channelType;

    private ChannelName channelName;

    private DmKey dmKey;

    private GuildId guildId;

    private ChannelMember owner;

    private Set<ChannelMember> members;

    private boolean showChannel;

    public void initializeChannel() {
        setId(new ChannelId(UUID.randomUUID()));
    }

    public void checkPostMessage(UserId channelMember) {
        if (members.stream().noneMatch(m -> m.getUserId().equals(channelMember))) {
            throw new ChannelDomainException("User is not a member of the channel");
        }
    }

    public void messageBelongsToChannel(Message message) {
        if (!super.getId().equals(message.getChannelId())) {
            throw new ChannelDomainException("Message does not belong to this channel");
        }
    }

    public static Channel dm(ChannelMember user1, ChannelMember user2) {
        Set<ChannelMember> members = new HashSet<>();
        members.add(user1);
        members.add(user2);
        return Channel.builder()
                .channelType(ChannelType.DM)
                .dmKey(new DmKey(user1.getUserId(), user2.getUserId()))
                .members(members)
                .build();
    }

    public void addParticipant(ChannelMember by, ChannelMember participant) {

        if (this.channelType != ChannelType.GROUP_DM) {
            throw new ChannelDomainException("Participants can only be added to group DMs");
        }

        if (!owner.getUserId().equals(by.getUserId())) {
            throw new ChannelDomainException("Only the owner can add participants");
        }

        if (members.stream().anyMatch(m -> m.getUserId().equals(participant.getUserId()))) {
            throw new ChannelDomainException("User is already a participant");
        }

        members.add(participant);
    }

    public static Channel groupDm(ChannelMember owner, String name, Set<ChannelMember> members) {

        if (members.stream().noneMatch(m -> m.getUserId().equals(owner.getUserId()))) {
            members.add(owner);
        }

        return Channel.builder()
                .channelType(ChannelType.GROUP_DM)
                .owner(owner)
                .members(members)
                .channelName(new ChannelName(name))
                .build();
    }

    public static Channel guildChannel(ChannelId channelId, GuildId guildId, String channelName,
            Set<ChannelMember> members) {
        return Channel.builder()
                .channelId(channelId)
                .channelType(ChannelType.GUILD_TEXT)
                .guildId(guildId)
                .members(members)
                .channelName(new ChannelName(channelName))
                .build();
    }

    public Boolean isParticipant(UserId userId) {
        return members.stream().anyMatch(m -> m.getUserId().equals(userId));
    }

    public void hide() {
        if (this.channelType != ChannelType.DM) {
            throw new ChannelDomainException("Only DM channels can be hidden");
        }

        this.showChannel = false;
    }

    public void isValidGroupDm() {
        if (this.members == null || this.members.size() < 3) {
            throw new ChannelDomainException("A group DM must have at least 3 members");
        }

        if (this.members.size() > 10) {
            throw new ChannelDomainException("A group DM cannot have more than 10 members");
        }
    }

    private Channel() {
    }

    private Channel(Builder builder) {
        super.setId(builder.channelId);
        this.channelType = builder.channelType;
        this.channelName = builder.channelName;
        this.dmKey = builder.dmKey;
        this.guildId = builder.guildId;
        this.owner = builder.owner;
        this.members = builder.members;
        this.showChannel = builder.showChannel;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ChannelId channelId;
        private ChannelType channelType;
        private ChannelName channelName;
        private DmKey dmKey;
        private GuildId guildId;
        private ChannelMember owner;
        private Set<ChannelMember> members;
        private boolean showChannel = true;

        private Builder() {
        }

        public Builder channelId(ChannelId channelId) {
            this.channelId = channelId;
            return this;
        }

        public Builder channelType(ChannelType channelType) {
            this.channelType = channelType;
            return this;
        }

        public Builder channelName(ChannelName channelName) {
            this.channelName = channelName;
            return this;
        }

        public Builder dmKey(DmKey dmKey) {
            this.dmKey = dmKey;
            return this;
        }

        public Builder guildId(GuildId guildId) {
            this.guildId = guildId;
            return this;
        }

        public Builder owner(ChannelMember owner) {
            this.owner = owner;
            return this;
        }

        public Builder showChannel(boolean showChannel) {
            this.showChannel = showChannel;
            return this;
        }

        public Builder members(Set<ChannelMember> members) {
            this.members = members;
            return this;
        }

        public Channel build() {
            return new Channel(this);
        }
    }

    public ChannelType getChannelType() {
        return channelType;
    }

    public ChannelName getChannelName() {
        return channelName;
    }

    public DmKey getDmKey() {
        return dmKey;
    }

    public GuildId getGuildId() {
        return guildId;
    }

    public ChannelMember getOwner() {
        return owner;
    }

    public Set<ChannelMember> getMembers() {
        return members;
    }

    public boolean isShowChannel() {
        return showChannel;
    }

}
