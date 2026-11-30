package com.strife.system.auth.service.security.repository;

import org.springframework.data.repository.CrudRepository;
import java.util.List;
import java.util.UUID;
import com.strife.system.auth.service.security.entity.RedisRefreshToken;

public interface RedisRefreshTokenRepository extends CrudRepository<RedisRefreshToken, UUID> {

    List<RedisRefreshToken> findByAccountId(UUID accountId);

    void deleteByAccountId(UUID accountId);

}
