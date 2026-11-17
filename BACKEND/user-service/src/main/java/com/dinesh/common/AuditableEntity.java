package com.dinesh.common;

import java.time.Instant;

import org.springframework.data.annotation.LastModifiedDate;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;

@MappedSuperclass
@Getter
public abstract class AuditableEntity extends BaseEntity {

	@LastModifiedDate
	private Instant updatedAt;

}
