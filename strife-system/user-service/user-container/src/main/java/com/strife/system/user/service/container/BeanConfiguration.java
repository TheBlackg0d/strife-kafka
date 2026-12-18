package com.strife.system.user.service.container;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.strife.system.user.service.domain.core.ProfileDomainService;
import com.strife.system.user.service.domain.core.ProfileDomainServiceImpl;
import com.strife.system.user.service.domain.core.RelationshipDomainService;
import com.strife.system.user.service.domain.core.RelationshipDomainServiceImpl;

@Configuration
public class BeanConfiguration {
    @Bean
    RelationshipDomainService relationshipDomainService() {
        return new RelationshipDomainServiceImpl();
    }

    @Bean
    ProfileDomainService profileDomainService() {
        return new ProfileDomainServiceImpl();
    }
}
