package com.strife.system.messaging.service.domain.core.valueobject;

import com.strife.system.domain.valueobject.UserId;

public class DmKey {

    private final UserId first;
    private final UserId second;

    public DmKey(UserId first, UserId second) {
        this.first = first;
        this.second = second;
    }

    public UserId getFirst() {
        return first;
    }

    public UserId getSecond() {
        return second;
    }

    public String dmKeyFor() {
        return first.getValue().toString().compareTo(second.getValue().toString()) <= 0
                ? first.getValue() + ":" + second.getValue()
                : second.getValue() + ":" + first.getValue();
    }
}
