package com.dinesh.document;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.dinesh.config.StorageProperties;
import com.dinesh.document.storage.B2StorageService;
import com.dinesh.document.storage.StorageKeyFactory;
import com.dinesh.workspace.Workspace;
import com.dinesh.workspace.WorkspaceService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DocumentService {

	private final WorkspaceService workspaceService;
	private final DocumentValidator documentValidator;
	private final LimitsProperties limitsProperties;
	private final DocumentRepository documentRepository;
	private final StorageProperties storageProperties;
	private final StorageKeyFactory storageKeyFactory;
	private final B2StorageService b2StorageService;

	public Document upload(UUID workspaceId, UUID ownerId, MultipartFile file, String displayNameOverride)
			throws Exception {
		Workspace workspace = workspaceService.get(workspaceId, ownerId);
		DocumentValidator.ValidateUpload validated = documentValidator.validate(file);
		assertWithinQuota(workspace, validated.sizeBytes());
		Document existing = documentRepository
				.findByWorkspace_IdAndChecksumSha256AndDeletedAtIsNull(workspaceId, validated.checksumSha256())
				.orElse(null);
		if (existing != null) {
			return existing;
		}
		String displayName = displayNameOverride != null && !displayNameOverride.isBlank() ? displayNameOverride
				: file.getOriginalFilename();
		Document doc = Document.create(workspace, ownerId, displayName, file.getOriginalFilename(),
				validated.sourceType(), validated.mimeType(), validated.sizeBytes(), validated.checksumSha256(),
				storageProperties.bucket(), "pending");
		doc = documentRepository.save(doc);
		String storageKey = storageKeyFactory.originalKey(workspaceId, doc.getId(), file.getOriginalFilename());
		doc.setStorageKey(storageKey);
		String contentType = file.getContentType() != null ? file.getContentType() : validated.mimeType();
		try {
			b2StorageService.put(storageKey, file.getInputStream(), file.getSize(), contentType);
		} catch (IOException e) {
			doc.markFailed("STORAGE_WRITE_FAILED", "Could not upload the file, please try again");
			documentRepository.save(doc);
			throw new UncheckedIOException(e);
		}
		doc.setStatus(DocumentStatus.UPLOADED);
		documentRepository.save(doc);
		workspaceService.adjustCounters(workspaceId, 1, validated.sizeBytes());
		return doc;
	}

	private void assertWithinQuota(Workspace workspace, Long additionalBytes) throws Exception {
		long limit = limitsProperties.workspaceBytes();
		if (workspace.getBytesUsed() + additionalBytes > limit) {
			throw new Exception("This workspace limit is only " + limit);
		}

	}
}
