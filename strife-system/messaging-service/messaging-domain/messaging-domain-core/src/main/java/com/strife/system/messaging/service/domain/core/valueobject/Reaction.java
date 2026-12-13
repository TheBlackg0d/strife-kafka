package com.strife.system.messaging.service.domain.core.valueobject;

import com.strife.system.domain.valueobject.UserId;

import java.util.Objects;

public class Reaction {

    private UserId userId;

    private String emoji;

    public Reaction(UserId userId, String emoji) {
        this.userId = userId;
        this.emoji = emoji;
    }

    public UserId getUserId() {
        return userId;
    }

    public String getEmoji() {
        return emoji;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reaction reaction = (Reaction) o;
        return Objects.equals(userId, reaction.userId) && Objects.equals(emoji, reaction.emoji);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, emoji);
    }

}
