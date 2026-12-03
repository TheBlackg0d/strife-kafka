package com.strife.system.user.service.application.service.ports.outputs.repository;

import java.util.Optional;
import java.util.Set;
import java.util.List;
import java.util.Map;

import java.util.UUID;
import com.strife.system.user.service.domain.core.entity.Profile;

public interface ProfileRepository {
    Optional<Profile> findById(UUID profileId);

    List<Profile> findAllById(Set<UUID> profileIds);

    Profile save(Profile profile);

    Optional<Profile> findByUsername(String username);

}
