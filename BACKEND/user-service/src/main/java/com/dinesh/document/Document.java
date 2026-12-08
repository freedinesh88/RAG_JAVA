package com.dinesh.document;

import java.util.UUID;

import com.dinesh.common.SoftDeletableEntity;
import com.dinesh.workspace.Workspace;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Document extends SoftDeletableEntity {

	@ManyToOne
	private Workspace workspace;

	@Column(nullable = false)
	private UUID uploadedBy;

	@Column(nullable = false)
	private String displayName;

	private String originalFilename;

	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private SourceType sourceType;

	@Column(nullable = false)
	private String mimetype;

	@Column(nullable = false)
	private long sizeBytes;

	@Column(nullable = false)
	private String checksumSha256;

	@Column(nullable = false)
	private String storageBucket;

	@Column(nullable = false)
	private String storageKey;

	private String extractedKey;

	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private DocumentStatus status;

	private Integer pageCount;

	private Integer charCount;

	private String errorCode;

	private String errorMessage;

	public static Document create(Workspace workspace, UUID uploadedBy, String displayName, String originalFilename,
			SourceType sourceType, String mimeType, long sizeBytes, String checksumSha256, String storageBucket,
			String storageKey) {
		Document document = new Document();
		document.setWorkspace(workspace);
		document.setUploadedBy(uploadedBy);
		document.setDisplayName(displayName);
		document.setOriginalFilename(originalFilename);
		document.setSourceType(sourceType);
		document.setMimetype(mimeType);
		document.setSizeBytes(sizeBytes);
		document.setChecksumSha256(checksumSha256);
		document.setStorageBucket(storageBucket);
		document.setStorageKey(storageKey);
		return document;
	}

	public void markFailed(String code, String message) {
		this.status = DocumentStatus.FAILED;
		this.errorCode = code;
		this.errorMessage = message;
	}
}
