package com.strife.system.messaging.service.application.service.port.input.service;

import java.util.List;
import com.strife.system.messaging.service.application.service.dto.query.message.ChannelMessageQuery;
import com.strife.system.messaging.service.application.service.dto.command.message.CreateMessageCommand;
import com.strife.system.messaging.service.application.service.dto.command.message.DeleteMessageCommand;
import com.strife.system.messaging.service.application.service.dto.command.message.UpdateMessageCommand;
import com.strife.system.messaging.service.application.service.dto.command.reaction.AddReactionCommand;
import com.strife.system.messaging.service.application.service.dto.command.reaction.RemoveReactionCommand;
import com.strife.system.messaging.service.application.service.dto.response.message.MessageResponse;

import jakarta.validation.Valid;

public interface MessageApplicationService {

    MessageResponse updateMessage(@Valid UpdateMessageCommand updateMessageCommand);

    List<MessageResponse> getMessagesByChannelId(ChannelMessageQuery channelMessageQuery);

    MessageResponse createMessage(@Valid CreateMessageCommand createMessageCommand);

    void deleteMessage(@Valid DeleteMessageCommand deleteMessageCommand);

    void removeReaction(@Valid RemoveReactionCommand removeReactionCommand);

    void addReaction(@Valid AddReactionCommand addReactionCommand);
}
