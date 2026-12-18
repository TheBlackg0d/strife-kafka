package com.strife.system.user.service.messaging.listener.kafka;

import java.util.List;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.listener.BatchListenerFailedException;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import com.strife.system.kafka.consumer.KafkaConsumer;
import com.strife.system.kafka.model.avro.AccountRegisteredAvroModel;
import com.strife.system.user.service.application.service.ports.inputs.message.listener.AccountRegisteredMessageListener;
import com.strife.system.user.service.messaging.mapper.UserMessagingDataMapper;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@AllArgsConstructor
public class AccountRegisteredKafkaListener implements KafkaConsumer<AccountRegisteredAvroModel> {

    private final UserMessagingDataMapper mapper;
    private final AccountRegisteredMessageListener accountRegisteredMessageListener;

    @Override
    @KafkaListener(id = "${user-service.account-registered-consumer-group-id}",
            topics = "${user-service.account-registered-topic-name}")
    public void receive(@Payload List<AccountRegisteredAvroModel> messages,
            @Header(KafkaHeaders.RECEIVED_KEY) List<String> keys,
            @Header(KafkaHeaders.RECEIVED_PARTITION) List<Integer> partitions,
            @Header(KafkaHeaders.OFFSET) List<Long> offsets) {

        log.info("{} account registered messages received with keys {}, partitions {} and offsets {}",
                messages.size(), keys, partitions, offsets);

        for (int i = 0; i < messages.size(); i++) {
            try {
                accountRegisteredMessageListener.accountRegistered(mapper.toAccountRegisteredMessage(messages.get(i)));
            } catch (RuntimeException e) {
                // tells the error handler which record failed: earlier records are committed,
                // this one is retried and then sent to the dead-letter topic, later ones are redelivered
                throw new BatchListenerFailedException("Failed to process account registered message", e, i);
            }
        }
    }

}
