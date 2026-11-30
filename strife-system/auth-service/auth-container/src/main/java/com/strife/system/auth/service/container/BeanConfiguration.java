package com.strife.system.auth.service.container;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.strife.system.auth.service.domain.core.AuthDomainService;
import com.strife.system.auth.service.domain.core.AuthDomainServiceImpl;

@Configuration
public class BeanConfiguration {

    @Bean
    AuthDomainService authDomainService() {
        return new AuthDomainServiceImpl();
    }
}
