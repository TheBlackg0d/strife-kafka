package com.strife.system.messaging.service.domain.core.valueobject;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.strife.system.messaging.service.domain.core.exception.MessageDomainException;

public class MessageContent {

    private final String text;

    private final List<MessageMedia> media;

    public MessageContent(String text, List<MessageMedia> media) {
        this.text = text;
        this.media = media == null ? List.of() : List.copyOf(media);
    }

    public MessageContent(String text) {
        this(text, List.of());
    }

    public String getText() {
        return text;
    }

    public List<MessageMedia> getMedia() {
        return media;
    }

    public boolean hasText() {
        return text != null && !text.isBlank();
    }

    public boolean hasMedia() {
        return !media.isEmpty();
    }

    public void isValidContent() {
        if (!hasText() && !hasMedia()) {
            throw new MessageDomainException("Message must have text or media");
        }
    }

    public MessageContent withText(String newText) {
        return new MessageContent(newText, media);
    }

    public MessageContent withoutMedia(MessageMedia mediaToRemove) {
        if (!media.contains(mediaToRemove)) {
            throw new MessageDomainException("Media not found in message");
        }
        List<MessageMedia> remaining = new ArrayList<>(media);
        remaining.remove(mediaToRemove);
        return new MessageContent(text, remaining);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        MessageContent that = (MessageContent) o;
        return Objects.equals(text, that.text) && media.equals(that.media);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text, media);
    }
}
