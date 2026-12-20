package com.strife.system.messaging.service.dataaccess.message.mapper;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.strife.system.common.user.dataaccess.entity.UserEntity;
import com.strife.system.domain.valueobject.UserId;
import com.strife.system.messaging.service.dataaccess.channel.entity.ChannelEntity;
import com.strife.system.messaging.service.dataaccess.message.entity.MessageEntity;
import com.strife.system.messaging.service.dataaccess.message.entity.MessageMediaEntity;
import com.strife.system.messaging.service.dataaccess.reaction.entity.ReactionEntity;
import com.strife.system.messaging.service.dataaccess.reaction.mapper.ReactionDataAccessMapper;
import com.strife.system.messaging.service.domain.core.entity.Message;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelId;
import com.strife.system.messaging.service.domain.core.valueobject.MessageContent;
import com.strife.system.messaging.service.domain.core.valueobject.MessageMedia;
import com.strife.system.messaging.service.domain.core.valueobject.MessagingId;
import com.strife.system.messaging.service.domain.core.valueobject.Reaction;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class MessageDataAccessMapper {

    private final ReactionDataAccessMapper reactionMapper;

    public Message toMessageDomain(MessageEntity messageEntity) {
        return Message.builder()
                .messagingId(new MessagingId(messageEntity.getId()))
                .content(toMessageContentDomain(messageEntity))
                .channelId(new ChannelId(messageEntity.getChannel().getId()))
                .senderId(new UserId(messageEntity.getSender().getId()))
                .createdAt(messageEntity.getTimestamp())
                .reactions(toReactionDomain(messageEntity.getReactions()))
                .updatedAt(messageEntity.getEditedAt())
                .build();
    }

    public MessageEntity toMessageEntity(Message message) {
        return MessageEntity.builder()
                .id(message.getId().getValue())
                .content(message.getContent().getText())
                .media(toMessageMediaEntity(message.getContent().getMedia()))
                .channel(ChannelEntity.builder().id(message.getChannelId().getValue()).build())
                .sender(UserEntity.builder().id(message.getSenderId().getValue()).build())
                .timestamp(message.getCreatedAt())
                .reactions(toReactionEntity(message.getReactions()))
                .editedAt(message.getUpdatedAt())
                .build();
    }

    private List<MessageMediaEntity> toMessageMediaEntity(List<MessageMedia> media) {
        return media.stream()
                .map(m -> MessageMediaEntity.builder()
                        .contentType(m.getContentType())
                        .originalName(m.getUrl())
                        .build())
                .toList();
    }

    private List<ReactionEntity> toReactionEntity(Set<Reaction> reactions) {
        return reactions.stream()
                .map(reaction -> ReactionEntity.builder()
                        .user(UserEntity.builder().id(reaction.getUserId().getValue()).build())
                        .emoji(reaction.getEmoji())
                        .build())
                .toList();
    }

    private MessageContent toMessageContentDomain(MessageEntity messageEntity) {
        return new MessageContent(messageEntity.getContent(), toMessageMediaDomain(messageEntity.getMedia()));
    }

    private List<MessageMedia> toMessageMediaDomain(List<MessageMediaEntity> mediaEntities) {
        return mediaEntities.stream()
                .map(mediaEntity -> new MessageMedia(mediaEntity.getContentType(), mediaEntity.getOriginalName()))
                .toList();
    }

    private Set<Reaction> toReactionDomain(List<ReactionEntity> reactionEntities) {
        return reactionEntities.stream()
                .map(reactionMapper::toReactionDomain)
                .collect(Collectors.toSet());
    }

}
