package com.strife.system.user.service.dataaccess.profile.repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.strife.system.user.service.dataaccess.profile.entity.ProfileEntity;

public interface ProfileJpaRepository extends JpaRepository<ProfileEntity, UUID> {

    List<ProfileEntity> findAllByIdIn(Set<UUID> profileIds);

    Optional<ProfileEntity> findByUsername(String username);
}
