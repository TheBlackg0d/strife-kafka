package com.strife.system.messaging.service.messaging.publisher;

import org.springframework.stereotype.Component;

import com.strife.system.kafka.model.avro.MessageChangedAvroModel;
import com.strife.system.kafka.model.avro.MessageEventTypeAvro;
import com.strife.system.kafka.producer.KafkaMessageHelper;
import com.strife.system.kafka.producer.service.KafkaProducer;
import com.strife.system.messaging.service.application.service.config.MessagingServiceConfigData;
import com.strife.system.messaging.service.application.service.port.output.message.publisher.MessageDeletedEventPublisher;
import com.strife.system.messaging.service.messaging.mapper.MessageEventDataMapper;

@Component
public class MessageDeletedEventKafkaPublisher extends AbstractMessageEventKafkaPublisher implements MessageDeletedEventPublisher {

    public MessageDeletedEventKafkaPublisher(KafkaProducer<String, MessageChangedAvroModel> kafkaProducer,
            MessageEventDataMapper messageEventDataMapper, MessagingServiceConfigData messagingServiceConfigData,
            KafkaMessageHelper kafkaMessageHelper) {
        super(kafkaProducer, messageEventDataMapper, messagingServiceConfigData, kafkaMessageHelper,
                MessageEventTypeAvro.DELETED);
    }
}
