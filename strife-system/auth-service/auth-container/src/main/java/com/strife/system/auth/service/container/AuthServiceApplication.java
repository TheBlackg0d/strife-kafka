package com.strife.system.auth.service.container;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.redis.repository.configuration.EnableRedisRepositories;

@EnableJpaRepositories(basePackages = "com.strife.system.auth.service.dataaccess")
@EntityScan(basePackages = { "com.strife.system.auth.service.dataaccess" })
@SpringBootApplication(scanBasePackages = "com.strife.system")
@EnableRedisRepositories(basePackages = { "com.strife.system.auth.service.security" })
@ConfigurationPropertiesScan(basePackages = {
        "com.strife.system.security",
        "com.strife.system.auth.service.security",
        "com.strife.system.auth.service.application",
        "com.strife.system.kafka.config.data"
})
public class AuthServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthServiceApplication.class, args);
    }

}
