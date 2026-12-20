package com.strife.system.messaging.service.dataaccess.channel.repository;

import com.strife.system.messaging.service.dataaccess.channel.entity.ChannelEntity;
import com.strife.system.messaging.service.domain.core.valueobject.ChannelType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface ChannelJpaRepository extends JpaRepository<ChannelEntity, UUID> {

    @Query("""
            SELECT c
            FROM channel c
            JOIN channel_member cm ON c.id = cm.channel_id
            WHERE cm.member_id = :memberId
            AND c.type IN :channelTypes
            """)
    List<ChannelEntity> findByChannelTypesAndMemberId(@Param("memberId") UUID memberId,
            @Param("channelTypes") Set<ChannelType> channelTypes);

    @Query("""
            SELECT c
            FROM channel c
            WHERE c.name = :name
            AND c.owner_id = :ownerId
            AND c.type = 'GROUP_DM'
            """)
    Optional<ChannelEntity> findGroupDmByNameAndOwnerId(@Param("name") String name, @Param("ownerId") UUID ownerId);
}
