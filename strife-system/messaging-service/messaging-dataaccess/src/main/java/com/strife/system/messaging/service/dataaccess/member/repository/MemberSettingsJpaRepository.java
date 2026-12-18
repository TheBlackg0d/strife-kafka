package com.strife.system.messaging.service.dataaccess.member.repository;

import com.strife.system.messaging.service.dataaccess.member.entity.MemberSettingsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MemberSettingsJpaRepository extends JpaRepository<MemberSettingsEntity, UUID> {

}
