package com.strife.system.messaging.service.container;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.strife.system")
@ConfigurationPropertiesScan(basePackages = { "com.strife.system.kafka.config.data",
        "com.strife.system.messaging.service.application.service.config",
        "com.strife.system.security" })
@EnableJpaRepositories(basePackages = { "com.strife.system.messaging.service.dataaccess",
        "com.strife.system.common.dataaccess" })
@EntityScan(basePackages = { "com.strife.system.messaging.service.dataaccess",
        "com.strife.system.common.dataaccess" })
public class MessagingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MessagingServiceApplication.class, args);
    }
}
