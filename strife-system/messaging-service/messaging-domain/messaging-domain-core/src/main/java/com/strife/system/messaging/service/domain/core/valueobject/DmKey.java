package com.strife.system.messaging.service.domain.core.valueobject;

import com.strife.system.domain.valueobject.UserId;

public class DmKey {

    private final UserId first;

    private final UserId second;

    private final String dmKey;

    public DmKey(UserId first, UserId second) {
        this.first = first;
        this.second = second;
        dmKey = dmKeyFor();
    }

    public DmKey(String dmKey) {
        this.dmKey = dmKey;
        this.first = null;
        this.second = null;
    }

    public UserId getFirst() {
        return first;
    }

    public UserId getSecond() {
        return second;
    }

    private String dmKeyFor() {
        return first.getValue().toString().compareTo(second.getValue().toString()) <= 0
                ? first.getValue() + ":" + second.getValue()
                : second.getValue() + ":" + first.getValue();
    }

    public String getDmKey() {
        return dmKey;
    }
}
