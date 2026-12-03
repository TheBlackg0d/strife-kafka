package com.strife.system.user.service.dataaccess.profile.adapter;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.strife.system.user.service.application.service.ports.outputs.repository.ProfileRepository;
import com.strife.system.user.service.dataaccess.profile.entity.ProfileEntity;
import com.strife.system.user.service.dataaccess.profile.mapper.ProfileDataMapper;
import com.strife.system.user.service.dataaccess.profile.repository.ProfileJpaRepository;
import com.strife.system.user.service.domain.core.entity.Profile;

@Component
public class ProfileRepositoryImpl implements ProfileRepository {

    private final ProfileJpaRepository profileJpaRepository;

    private final ProfileDataMapper profileDataMapper;

    public ProfileRepositoryImpl(ProfileJpaRepository profileJpaRepository, ProfileDataMapper profileDataMapper) {
        this.profileJpaRepository = profileJpaRepository;
        this.profileDataMapper = profileDataMapper;
    }

    @Override
    public Optional<Profile> findById(UUID profileId) {
        return profileJpaRepository.findById(profileId)
                .map(profileDataMapper::profileEntityToProfile);
    }

    @Override
    public List<Profile> findAllById(Set<UUID> profileIds) {
        return profileJpaRepository.findAllByIdIn(profileIds)
                .stream()
                .map(profileDataMapper::profileEntityToProfile)
                .toList();
    }

    @Override
    public Profile save(Profile profile) {
        ProfileEntity profileEntity = profileJpaRepository.save(profileDataMapper.profileToProfileEntity(profile));
        return profileDataMapper.profileEntityToProfile(profileEntity);
    }

    @Override
    public Optional<Profile> findByUsername(String username) {
        return profileJpaRepository.findByUsername(username)
                .map(profileDataMapper::profileEntityToProfile);
    }

}
