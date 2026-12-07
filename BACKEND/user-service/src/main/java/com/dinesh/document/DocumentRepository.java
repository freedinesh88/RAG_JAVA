package com.dinesh.document;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DocumentRepository extends JpaRepository<Document, UUID> {
	Optional<Document> findByIdAndWorkspace_OwnerIdAndDeletedAtIsNull(UUID id, UUID ownerId);

	Optional<Document> findByIdAndDeletedAtIsNull(UUID id);

	Optional<Document> findByWorkspace_IdAndChecksumSha256AndDeletedAtIsNull(UUID workspaceId, String checksum);

	Optional<Document> findByIdAndWorkspace_IdAndDeletedAtIsNull(UUID id, UUID workspaceId);

	@Query("""
		    SELECT d FROM Document d
		    WHERE d.workspace.id = :workspaceId
		      AND d.deletedAt IS NULL
		      AND (:status IS NULL OR d.status = :status)
		      AND (:sourceType IS NULL OR d.sourceType = :sourceType)
		      AND (
		          :q IS NULL
		          OR LOWER(d.displayName) LIKE LOWER(CONCAT('%', :q, '%'))
		          OR LOWER(d.description) LIKE LOWER(CONCAT('%', :q, '%'))
		      )
		    """)
		Page<Document> search(
		        @Param("workspaceId") UUID workspaceId,
		        @Param("status") DocumentStatus status,
		        @Param("sourceType") SourceType sourceType,
		        @Param("q") String q,
		        Pageable pageable
		);
}
