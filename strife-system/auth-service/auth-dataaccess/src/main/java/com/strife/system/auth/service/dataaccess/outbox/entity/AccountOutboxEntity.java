package com.strife.system.auth.service.dataaccess.outbox.entity;

import com.strife.system.common.dataaccess.outbox.entity.OutboxEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "account_outbox")
@SuperBuilder
@NoArgsConstructor
public class AccountOutboxEntity extends OutboxEntity {

}
