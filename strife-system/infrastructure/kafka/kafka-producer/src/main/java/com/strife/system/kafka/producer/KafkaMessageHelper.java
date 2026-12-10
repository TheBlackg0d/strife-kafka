package com.strife.system.kafka.producer;

import org.springframework.stereotype.Component;

import com.strife.system.domain.exception.InvalidDomainRessourceException;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Component
public class KafkaMessageHelper {

    private final ObjectMapper objectMapper;

    public KafkaMessageHelper(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public <T> T getEventPayload(String payload, Class<T> clazz) {
        try {
            return objectMapper.readValue(payload, clazz);
        } catch (JacksonException e) {
            log.error("Failed to deserialize event payload into {}", clazz.getSimpleName(), e);
            throw new InvalidDomainRessourceException("Failed to deserialize event payload", e);
        }
    }

}
