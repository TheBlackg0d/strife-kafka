package com.strife.system.messaging.service.domain.core.valueobject;

import java.util.Objects;

public class MessageMedia {

    private String contentType;

    private String url;

    public MessageMedia(String contentType, String url) {
        this.contentType = contentType;
        this.url = url;
    }

    public String getContentType() {
        return contentType;
    }

    public String getUrl() {
        return url;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MessageMedia that = (MessageMedia) o;
        return Objects.equals(contentType, that.contentType) && Objects.equals(url, that.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(contentType, url);
    }
}
